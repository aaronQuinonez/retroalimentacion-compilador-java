#!/usr/bin/env python3
"""Piloto C0 y comparación pareada de C0/C1/C2 sobre un banco Java/JUnit."""
import argparse
import hashlib
import json
import os
from pathlib import Path
import re
import shutil
from statistics import mean
import subprocess
from tempfile import TemporaryDirectory
import time
from urllib.error import HTTPError
from urllib.request import Request, urlopen
from uuid import uuid4

K = 5
STOP = "VEREDICTO: SIN_CAMBIOS"
REVISE = "VEREDICTO: CORREGIR"
SYSTEM = "Implementas y revisas código Java 21 según una especificación. Responde en español cuando se pida una crítica."


def save(path, data):
    tmp = path.with_suffix(".tmp")
    tmp.write_text(json.dumps(data, ensure_ascii=False, indent=2, allow_nan=False) + "\n", encoding="utf-8")
    tmp.replace(path)


def task_bank(root):
    tasks = {}
    for spec in sorted(root.glob("tareas/*/especificacion.md")):
        task = spec.parent.name
        if not re.fullmatch(r"[A-Za-z0-9_-]+", task):
            raise ValueError(f"Identificador de tarea inválido: {task}")
        references = sorted((root / "referencia" / task).glob("*.java"))
        tests = sorted((root / "oculto" / task).glob("*Test.java"))
        if len(references) != 1 or len(tests) != 1:
            raise ValueError(f"{task}: se requiere una clase de referencia y un archivo JUnit")
        test = tests[0]
        test_source = test.read_text(encoding="utf-8")
        total = len(re.findall(r"(?m)^\s*@Test\b", test_source))
        package = re.search(r"(?m)^\s*package\s+([\w.]+);", test_source)
        test_class = f"{package[1]}.{test.stem}" if package else test.stem
        if total < 1:
            raise ValueError(f"{task}: no se encontraron métodos @Test")
        tasks[task] = dict(spec=spec, reference=references[0], test=test, test_class=test_class, total=total)
    if not tasks:
        raise ValueError("El banco no contiene tareas reconocibles")
    return tasks


class Java:
    def __init__(self, image, root, junit, hamcrest):
        self.image = image
        self.sources = sorted((root / "base" / "src").rglob("*.java"))
        self.jars = [junit, hamcrest]
        probe = subprocess.run(["docker", "image", "inspect", image, "--format", "{{.Id}}"],
                               text=True, capture_output=True, timeout=15)
        if probe.returncode:
            raise RuntimeError(f"Docker no puede acceder a la imagen local {image}: {probe.stderr.strip()}")
        self.image_id = probe.stdout.strip()

    def invoke(self, work, args, timeout=45):
        name = f"a2-java-{uuid4().hex}"
        command = [
            "docker", "run", "--rm", "--name", name, "--pull=never", "--network=none",
            "--read-only", "--cap-drop=ALL", "--security-opt=no-new-privileges",
            "--pids-limit=128", "--memory=768m", "--cpus=1", "--tmpfs", "/tmp:rw,nosuid,nodev",
            *([] if os.name == "nt" else ["--user", f"{os.getuid()}:{os.getgid()}"]),
            "--mount", f"type=bind,source={work.resolve()},target=/work",
            "--workdir", "/work", self.image_id, *args,
        ]
        started = time.perf_counter()
        try:
            result = subprocess.run(command, capture_output=True, text=True, encoding="utf-8",
                                    errors="replace", timeout=timeout)
        except subprocess.TimeoutExpired as error:
            subprocess.run(["docker", "rm", "-f", name], capture_output=True, timeout=15, check=False)
            raise TimeoutError(f"Se agotó el tiempo en {args[0]}") from error
        if result.returncode in (125, 126, 127):
            raise RuntimeError(f"Fallo de infraestructura Docker: {result.stderr.strip()}")
        return result, time.perf_counter() - started

    def prepare(self, work):
        (work / "base").mkdir()
        for i, source in enumerate(self.sources):
            target = work / "base" / str(i) / source.name
            target.parent.mkdir()
            shutil.copyfile(source, target)
        sources = [p.relative_to(work).as_posix() for p in (work / "base").glob("*/*.java")]
        (work / "base-clases").mkdir()
        if sources:
            result, _ = self.invoke(work, ["javac", "--release", "21", "-proc:none", "-d", "base-clases", *sources])
            if result.returncode:
                raise RuntimeError(f"El proyecto base no compila: {result.stderr}")

    def compile(self, work, filename, code):
        (work / filename).write_text(code, encoding="utf-8")
        (work / "clases").mkdir()
        return self.invoke(work, ["javac", "--release", "21", "-encoding", "UTF-8", "-proc:none",
                                  "-Xmaxerrs", "50", "-cp", "base-clases", "-d", "clases", filename])

    def diagnostics(self, task, code):
        with TemporaryDirectory(prefix="a2-c2-") as path:
            work = Path(path)
            self.prepare(work)
            result, elapsed = self.compile(work, task["reference"].name, code)
        errors = self.extract_diagnostics(result.stderr)
        if result.returncode and not errors:
            raise RuntimeError("javac terminó sin un diagnóstico de fuente reconocido")
        return {"compila": not result.returncode, "errores": errors, "segundos": elapsed}

    @staticmethod
    def extract_diagnostics(stderr):
        errors = []
        for line in stderr.splitlines():
            headline = re.fullmatch(r"([^:\n]+\.java):(\d+): error: (.+)", line)
            detail = re.fullmatch(r"\s*(symbol|location|required|found|reason|where)\s*:\s*(.+)", line)
            if headline:
                errors.append(dict(archivo=headline[1], linea=int(headline[2]), mensaje=headline[3], detalles=[]))
            elif errors and detail:
                errors[-1]["detalles"].append(f"{detail[1]}: {detail[2]}")
        return errors

    def evaluate(self, task, code):
        with TemporaryDirectory(prefix="a2-junit-") as path:
            work = Path(path)
            self.prepare(work)
            result, _ = self.compile(work, task["reference"].name, code)
            if result.returncode:
                errors = self.extract_diagnostics(result.stderr)
                if not errors:
                    raise RuntimeError("javac terminó sin un diagnóstico de fuente reconocido")
                return dict(compila=False, superadas=0, total=task["total"], estado="NO_COMPILA", errores=errors)
            for i, jar in enumerate(self.jars):
                shutil.copyfile(jar, work / f"lib{i}.jar")
            shutil.copyfile(task["test"], work / task["test"].name)
            (work / "pruebas").mkdir()
            cp = "clases:base-clases:lib0.jar:lib1.jar"
            result, _ = self.invoke(work, ["javac", "--release", "21", "-proc:none", "-encoding", "UTF-8",
                                           "-cp", cp, "-d", "pruebas", task["test"].name])
            if result.returncode:
                return {**self.outcome(task, "API_INCOMPATIBLE", 0),
                        "errores": self.extract_diagnostics(result.stderr)}
            try:
                result, _ = self.invoke(work, ["java", "-cp", f"pruebas:{cp}", "org.junit.runner.JUnitCore",
                                               task["test_class"]], timeout=10)
            except TimeoutError:
                return self.outcome(task, "TIEMPO_AGOTADO", 0)
        ok = re.search(r"(?m)^OK \((\d+) tests?\)\s*$", result.stdout)
        fails = re.search(r"(?m)^Tests run: (\d+),\s+Failures: (\d+)\s*$", result.stdout)
        if result.returncode == 0 and ok and int(ok[1]) == task["total"]:
            return self.outcome(task, "OK", task["total"])
        if fails and int(fails[1]) == task["total"] and int(fails[2]) > 0:
            return self.outcome(task, "FALLOS", int(fails[1]) - int(fails[2]))
        return self.outcome(task, "ERROR_EJECUCION", 0)

    @staticmethod
    def outcome(task, status, passed):
        return dict(compila=True, superadas=passed, total=task["total"], estado=status, errores=[])


class Model:
    def __init__(self, provider, model, max_tokens, temperature):
        self.provider = provider
        self.model = model
        self.max_tokens = max_tokens
        self.temperature = temperature
        self.seed = None
        self.key = os.environ.get("ANTHROPIC_API_KEY")
        if provider == "anthropic" and not self.key:
            raise ValueError("Configure ANTHROPIC_API_KEY en el entorno de ejecución")

    def call(self, prompt, stage, directory):
        if self.provider == "codex":
            return self.call_codex(prompt, stage, directory)
        messages = [{"role": "user", "content": prompt}]
        if self.provider == "anthropic":
            url = "https://api.anthropic.com/v1/messages"
            headers = {"x-api-key": self.key, "anthropic-version": "2023-06-01"}
            body = {"model": self.model, "max_tokens": self.max_tokens, "system": SYSTEM, "messages": messages}
            if self.temperature is not None:
                body["temperature"] = self.temperature
        else:
            url = os.environ.get("OLLAMA_URL", "http://127.0.0.1:11434").rstrip("/") + "/api/chat"
            headers = {}
            options = {"num_predict": self.max_tokens}
            if self.seed is not None:
                options["seed"] = self.seed
            if self.temperature is not None:
                options["temperature"] = self.temperature
            body = {"model": self.model, "stream": False, "options": options,
                    "messages": [{"role": "system", "content": SYSTEM}, *messages]}
        started = time.perf_counter()
        record = {"etapa": stage, "solicitud": body, "proveedor": self.provider}
        path = directory / f"{stage}.json"
        try:
            request = Request(url, data=json.dumps(body).encode(), method="POST",
                              headers={"content-type": "application/json", **headers})
            with urlopen(request, timeout=180) as response:
                data = json.load(response)
                record["id_solicitud"] = response.headers.get("request-id")
            record.update(segundos=time.perf_counter() - started, respuesta=data)
            if self.provider == "anthropic":
                reason = data.get("stop_reason")
                text = "\n".join(block["text"] for block in data["content"] if block["type"] == "text")
                usage = data["usage"]
            else:
                reason = data.get("done_reason")
                text = data["message"]["content"]
                usage = {"input_tokens": data["prompt_eval_count"], "output_tokens": data["eval_count"]}
            record["uso"] = usage
            if reason in ("refusal", "max_tokens", "length", "tool_use") or not text.strip():
                raise ValueError(f"Respuesta no evaluable: {reason}")
            return text
        except HTTPError as error:
            record["error_http"] = {"status": error.code, "cuerpo": error.read().decode(errors="replace")}
            raise RuntimeError(f"{stage}: el proveedor respondió con HTTP {error.code}") from None
        finally:
            record.setdefault("segundos", time.perf_counter() - started)
            save(path, record)


    def call_codex(self, prompt, stage, directory):
        started = time.perf_counter()
        message = f"{SYSTEM} Responde directamente, sin herramientas.\n\n{prompt}"
        record = {"etapa": stage, "proveedor": self.provider, "modelo": self.model, "solicitud": message}
        path = directory / f"{stage}.json"
        try:
            with TemporaryDirectory(prefix="a2-codex-sesion-") as work:
                command = [
                    "codex", "-a", "never", "exec", "--ephemeral", "--ignore-user-config", "--ignore-rules",
                    "--sandbox", "read-only", "--skip-git-repo-check", "--json", "-C", work,
                    "--disable", "shell_tool", "--disable", "unified_exec", "--disable", "multi_agent",
                    "--disable", "memories", "-c", 'web_search="disabled"', "-m", self.model, "-",
                ]
                result = subprocess.run(command, input=message, text=True, capture_output=True, timeout=240)
            record["salida"] = result.stdout
            record["errores_cli"] = result.stderr
            if result.returncode:
                raise RuntimeError(f"Codex CLI terminó con código {result.returncode}; vea {path.name}")
            events = [json.loads(line) for line in result.stdout.splitlines() if line.strip()]
            allowed = {"agent_message", "reasoning", "plan"}
            if any(event["item"]["type"] not in allowed for event in events if event.get("item")):
                raise RuntimeError("Se invalidó la respuesta porque Codex inició una acción fuera del protocolo")
            complete = [event for event in events if event["type"] == "turn.completed"]
            responses = [event["item"]["text"] for event in events if event["type"] == "item.completed"
                         and event["item"]["type"] == "agent_message"]
            if len(complete) != 1 or not responses or not responses[-1].strip():
                raise RuntimeError("Codex CLI no devolvió una respuesta y su telemetría")
            usage = complete[0]["usage"]
            record["uso"] = {**usage, "cache_read_input_tokens": usage.get("cached_input_tokens", 0)}
            return responses[-1]
        except subprocess.TimeoutExpired as error:
            raise TimeoutError("Se agotó el tiempo de Codex CLI") from error
        finally:
            record["segundos"] = time.perf_counter() - started
            save(path, record)


def java_source(text, expected_class):
    text = text.strip()
    fence = re.compile(r"^[ \t]*```[ \t]*(?:java)?[ \t]*\r?\n(.*?)^[ \t]*```[ \t]*\r?$",
                       re.I | re.M | re.S)
    blocks = list(dict.fromkeys(match[1].strip() for match in fence.finditer(text)))
    if len(blocks) > 1:
        declaration = re.compile(rf"\b(?:class|interface|enum|record)\s+{re.escape(expected_class)}\b")
        blocks = [block for block in blocks if declaration.search(block)]
        if len(blocks) != 1:
            raise ValueError("Respuesta sin un único bloque para la clase solicitada")
    if blocks and blocks[0]:
        return blocks[0] + "\n"
    prefix = r"(?:package\s|import\s|/\*|//|@\w|(?:(?:public|final|abstract|sealed|non-sealed|strictfp)\s+)*(?:class|interface|enum|record)\s)"
    if re.match(prefix, text):
        return text + "\n"
    raise ValueError("Respuesta sin un archivo Java reconocible")


def extract_verdict(feedback, flexible=False):
    if flexible:
        decisions = set()
        for line in feedback.splitlines():
            # Markdown: encabezado (###), cita (>) y énfasis con * o ` en cualquier parte de la línea.
            line = re.sub(r"[`*]", "", line).strip().lstrip("#>").strip().removesuffix(".").rstrip()
            match = re.fullmatch(r"VEREDICTO:[ \t]*(SIN(?:_| )CAMBIOS|CORREGIR)", line, re.I)
            if match:
                decisions.add("VEREDICTO: " + match[1].upper().replace(" ", "_"))
        if len(decisions) == 1:
            return decisions.pop()
    else:
        lines = feedback.strip().splitlines()
        if lines and lines[-1] in (STOP, REVISE):
            return lines[-1]
    raise ValueError("C1 no emitió un veredicto válido")


def branch(condition, task, directory, initial, model, java, max_edits=K, flexible_verdict=False):
    directory.mkdir()
    versions = [initial]
    (directory / "v0.java").write_text(initial, encoding="utf-8")
    spec = task["spec"].read_text(encoding="utf-8")
    for turn in range(max_edits + 1):
        code = versions[-1]
        if condition == "C0" or (condition == "C1" and turn == max_edits):
            break
        if condition == "C1":
            feedback = model.call(
                f"Especificación:\n{spec}\n\nCódigo:\n{code}\n\n"
                f"Critica el código. Termina con una línea exacta {STOP} o {REVISE}.",
                f"critica_{turn + 1}", directory,
            )
            if extract_verdict(feedback, flexible_verdict) == STOP:
                break
        else:
            diagnostics = java.diagnostics(task, code)
            save(directory / f"javac_{turn}.json", diagnostics)
            if diagnostics["compila"] or turn == max_edits:
                break
            feedback = json.dumps(diagnostics["errores"], ensure_ascii=False)
        amended = java_source(model.call(
            f"Especificación:\n{spec}\n\nCódigo:\n{code}\n\n"
            f"Retroalimentación:\n{feedback}\n\nEntrega solo el archivo Java completo corregido.",
            f"correccion_{turn + 1}", directory,
        ), task["reference"].stem)
        versions.append(amended)
        (directory / f"v{turn + 1}.java").write_text(amended, encoding="utf-8")
    return versions


def measure(runs, max_edits=K):
    initial, final = zip(*[(run[0], run[-1]) for run in runs])
    changes = [int(f["compila"]) - int(i["compila"]) for i, f in zip(initial, final)]
    first = [next((k for k, entry in enumerate(run) if entry["compila"]), None) for run in runs]
    functional = [int(f["estado"] == "OK") - int(i["estado"] == "OK") for i, f in zip(initial, final)]
    return dict(
        N=len(runs), TC0=100 * mean(i["compila"] for i in initial), TC=100 * mean(f["compila"] for f in final),
        Pass0=100 * mean(i["estado"] == "OK" for i in initial), Pass1=100 * mean(f["estado"] == "OK" for f in final),
        TPS=100 * mean(f["superadas"] / f["total"] for f in final), Iter=mean(len(run) - 1 for run in runs),
        Rep=changes.count(1), Reg=changes.count(-1), DG=100 * mean(changes),
        RepF=functional.count(1), RegF=functional.count(-1), DGF=100 * mean(functional),
        sin_compilar=sum(k is None for k in first),
        API=sum(f["estado"] == "API_INCOMPATIBLE" for f in final),
        Success=[100 * mean(k is not None and k <= t for k in first) for t in range(max_edits + 1)],
        fallo_inicial_compilacion=sum(not i["compila"] for i in initial),
        fallo_inicial_compila_pero_no_pasa=sum(i["compila"] and i["estado"] != "OK" for i in initial),
    )


def resource_totals(events):
    keys = ("input_tokens", "output_tokens", "cache_creation_input_tokens", "cache_read_input_tokens")
    usages = [event["uso"] for event in events if "uso" in event]
    return {"llamadas_modelo": len(events), "llamadas_con_tokens": len(usages),
            "segundos_api": sum(event["segundos"] for event in events),
            **{key: sum(usage.get(key, 0) for usage in usages) for key in keys}}


def record_resources(entry, conditions):
    initial = json.loads((entry / "generacion.json").read_text(encoding="utf-8"))
    branches = {}
    for c in conditions:
        records = [json.loads(f.read_text(encoding="utf-8")) for f in sorted((entry / c).glob("*.json"))]
        calls = [record for record in records if "proveedor" in record or "uso" in record]
        compiler = [record for record in records if "compila" in record]
        branches[c] = {
            "incremental": resource_totals(calls),
            "con_generacion_compartida": resource_totals([initial, *calls]),
            "llamadas_compilador": len(compiler),
            "segundos_compilador": sum(item["segundos"] for item in compiler),
        }
    save(entry / "consumos.json", {"generacion_compartida": resource_totals([initial]), "ramas": branches})


def summarize(output, expected, conditions, max_edits=K, reached_deadline=False):
    observations = [json.loads(f.read_text(encoding="utf-8")) for f in sorted(output.glob("*/r*/mediciones.json"))]
    rows = {c: [obs[c] for obs in observations if c in obs] for c in conditions}
    result = {
        "bloques_previstos": expected,
        "bloques_iniciados": sum(p.is_dir() for p in output.glob("*/r*")),
        "detenido_por_limite_de_tiempo": reached_deadline,
        "bloques_completos": sum(all(c in obs for c in conditions) for obs in observations),
        "bloques_evaluados_por_condicion": {c: len(runs) for c, runs in rows.items()},
        "metricas": {c: measure(runs, max_edits) for c, runs in rows.items() if runs},
    }
    pairs = [(obs["C2"], obs["C1"]) for obs in observations if "C2" in obs and "C1" in obs]
    if pairs:
        def contrast(f):
            comparisons = [(f(left[-1]), f(right[-1])) for left, right in pairs]
            return {"favorecen_C2": sum(x and not y for x, y in comparisons),
                    "favorecen_C1": sum(y and not x for x, y in comparisons),
                    "delta_pp": 100 * mean(int(x) - int(y) for x, y in comparisons)}
        result["contraste_descriptivo_C2_C1"] = {
            "pares": len(pairs),
            "compilacion": contrast(lambda item: item["compila"]),
            "funcional": contrast(lambda item: item["estado"] == "OK"),
            "diferencia_media_ediciones": mean(len(left) - len(right) for left, right in pairs),
        }
    save(output / "resumen.json", result)


def fingerprint(root, tasks):
    files = sorted({task[field] for task in tasks.values() for field in ("spec", "reference", "test")}
                   | set((root / "base" / "src").rglob("*.java")))
    return {str(f.relative_to(root)): hashlib.sha256(f.read_bytes()).hexdigest() for f in files}


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("--banco", type=Path, required=True)
    parser.add_argument("--junit", type=Path, required=True)
    parser.add_argument("--hamcrest", type=Path, required=True)
    parser.add_argument("--imagen-java", default="eclipse-temurin:21-jdk")
    parser.add_argument("--modo", choices=("piloto", "ensayo"), required=True)
    parser.add_argument("--proveedor", choices=("anthropic", "ollama", "codex"), required=True)
    parser.add_argument("--modelo", required=True)
    parser.add_argument("--salida", type=Path, required=True)
    parser.add_argument("--repeticiones", type=int, default=1)
    parser.add_argument("--tareas", help="IDs de tareas separados por comas; por defecto se usan todas")
    parser.add_argument("--max-tokens", type=int, default=4096)
    parser.add_argument("--max-ediciones", type=int, default=K, help="Máximo de ediciones por rama")
    parser.add_argument("--limite-minutos", type=int, help="Después del plazo no inicia más bloques")
    parser.add_argument("--veredicto-flexible", action="store_true", help="Acepta un veredicto explícito sin ambigüedad")
    parser.add_argument("--temperatura", type=float)
    parser.add_argument("--semilla", type=int, help="Solo Ollama; se incrementa una vez por bloque")
    parser.add_argument("--orden-rondas", action="store_true", help="Recorre todo el banco antes de repetir")
    parser.add_argument("--solo-validar", action="store_true", help="Valida las referencias sin consultar el modelo")
    args = parser.parse_args()
    if args.repeticiones <= 0 or args.max_tokens <= 0:
        parser.error("Repeticiones y límite de tokens deben ser positivos")
    if args.max_ediciones < 0 or (args.limite_minutos is not None and args.limite_minutos <= 0):
        parser.error("Las ediciones deben ser no negativas y el límite en minutos debe ser positivo")
    if args.semilla is not None and (args.proveedor != "ollama" or args.semilla < 0):
        parser.error("La semilla debe ser no negativa y solo se admite con Ollama")
    if args.proveedor == "codex" and (args.temperatura is not None or args.max_tokens != 4096):
        parser.error("Codex CLI no admite fijar temperatura ni límite de salida desde este arnés")
    for dep in (args.junit, args.hamcrest):
        if not dep.is_file():
            parser.error(f"No se encontró la dependencia {dep}")
    root = args.banco.resolve()
    tasks = task_bank(root)
    if args.tareas:
        selected = args.tareas.split(",")
        if len(set(selected)) != len(selected) or any(tid not in tasks for tid in selected):
            parser.error("Las tareas deben existir en el banco y no repetirse")
        tasks = {tid: tasks[tid] for tid in selected}
    model = Model(args.proveedor, args.modelo, args.max_tokens, args.temperatura)
    java = Java(args.imagen_java, root, args.junit.resolve(), args.hamcrest.resolve())
    conditions = ("C0",) if args.modo == "piloto" else ("C0", "C1", "C2")
    output = args.salida.resolve()
    output.mkdir(parents=True)
    save(output / "configuracion.json", {
        **{key: str(value) if isinstance(value, Path) else value for key, value in vars(args).items()},
        "imagen_id": java.image_id, "K": args.max_ediciones, "huella_banco": fingerprint(root, tasks),
        "sha256_dependencias": {dep.name: hashlib.sha256(dep.read_bytes()).hexdigest()
                                for dep in (args.junit, args.hamcrest)},
    })
    deadline = None if args.limite_minutos is None else time.monotonic() + 60 * args.limite_minutos
    # Valida cada prueba con su referencia antes de hacer llamadas al modelo.
    checks = {tid: java.evaluate(task, task["reference"].read_text(encoding="utf-8")) for tid, task in tasks.items()}
    save(output / "validacion_referencias.json", checks)
    if any(result["estado"] != "OK" for result in checks.values()):
        raise RuntimeError("Una referencia falló. Revise validacion_referencias.json antes de ejecutar.")
    if args.solo_validar:
        print(f"Referencias válidas: {len(checks)}. No se llamó al modelo.", flush=True)
        return
    repeats = range(1, args.repeticiones + 1)
    if args.orden_rondas:
        blocks = ((tid, task, repeat) for repeat in repeats for tid, task in tasks.items())
    else:
        blocks = ((tid, task, repeat) for tid, task in tasks.items() for repeat in repeats)
    expected = len(tasks) * args.repeticiones
    reached_deadline = False
    for index, (tid, task, repeat) in enumerate(blocks):
        if deadline is not None and time.monotonic() >= deadline:
            reached_deadline = True
            print("Se alcanzó el límite de tiempo. Se guardarán los bloques ya procesados.", flush=True)
            break
        entry = output / tid / f"r{repeat}"
        entry.mkdir(parents=True)
        started = time.monotonic()
        if args.semilla is not None:
            model.seed = args.semilla + index
        failures = {}
        measurements = {}
        try:
            spec = task["spec"].read_text(encoding="utf-8")
            initial = java_source(model.call(f"{spec}\n\nEntrega solo la clase Java completa.", "generacion", entry),
                                  task["reference"].stem)
        except (ValueError, RuntimeError, OSError, KeyError, TimeoutError) as error:
            failures["generacion"] = {"error": str(error), "tipo": type(error).__name__}
        else:
            branches = {}
            for condition in conditions:
                try:
                    branches[condition] = branch(
                        condition, task, entry / condition, initial, model, java,
                        args.max_ediciones, args.veredicto_flexible,
                    )
                except (ValueError, RuntimeError, OSError, KeyError, TimeoutError) as error:
                    failures[condition] = {"error": str(error), "tipo": type(error).__name__}
            record_resources(entry, conditions)
            # Las pruebas ocultas se ejecutan después de las ramas. Nunca alimentan sus mensajes.
            for condition, versions in branches.items():
                try:
                    measurements[condition] = [java.evaluate(task, v) for v in versions]
                except (ValueError, RuntimeError, OSError, KeyError, TimeoutError) as error:
                    failures[condition] = {"error": str(error), "tipo": type(error).__name__}
        if measurements:
            save(entry / "mediciones.json", measurements)
        if failures:
            save(entry / "incidente.json", failures)
            print(f"{tid}/r{repeat}: incompleto ({', '.join(failures)})", flush=True)
        else:
            print(f"{tid}/r{repeat}: completo", flush=True)
        save(entry / "duracion_bloque.json", {"segundos": time.monotonic() - started, "semilla": model.seed})
        summarize(output, expected, conditions, args.max_ediciones)
    summarize(output, expected, conditions, args.max_ediciones, reached_deadline)
    if any(output.glob("*/r*/incidente.json")):
        raise SystemExit("Hubo bloques incompletos. Revise los incidentes antes de interpretar el resumen.")


if __name__ == "__main__":
    main()
