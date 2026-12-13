#!/usr/bin/env python3
"""Analiza un ensayo C0/C1/C2 y conserva la tarea como unidad de inferencia."""
import argparse
from collections import Counter, defaultdict
import csv
from fractions import Fraction
from itertools import product
import json
from pathlib import Path
from statistics import mean

from repetir import measure, save

CONDITIONS = ("C0", "C1", "C2")


def read(path):
    if path.exists():
        return json.loads(path.read_text(encoding="utf-8"))
    return {}


def first_compile(versions):
    return next((k for k, result in enumerate(versions) if result["compila"]), None)


def contrast(task_pairs, outcome, scale):
    per_task = []
    wins = losses = 0
    for pairs in task_pairs.values():
        differences = [outcome(c2) - outcome(c1) for c2, c1 in pairs]
        wins += sum(d > 0 for d in differences)
        losses += sum(d < 0 for d in differences)
        per_task.append(Fraction(sum(differences), len(differences)))
    nonzero = [d for d in per_task if d]
    p_value = None
    if nonzero:
        threshold = abs(sum(nonzero))
        assignments = product((-1, 1), repeat=len(nonzero))
        extreme = sum(abs(sum(sign * d for sign, d in zip(signs, nonzero))) >= threshold
                      for signs in assignments)
        p_value = extreme / 2 ** len(nonzero)
    return {
        "diferencia_media_por_tarea": float(scale * mean(per_task)) if per_task else None,
        "bloques_diferencia_positiva": wins,
        "bloques_diferencia_negativa": losses,
        "tareas_con_diferencia_media_no_nula": len(nonzero),
        "p_exacto_bilateral_por_tarea": p_value,
    }


def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("corrida", type=Path)
    args = parser.parse_args()
    config = read(args.corrida / "configuracion.json")
    k = config["K"]
    task_pairs = defaultdict(list)
    groups = defaultdict(list)
    common = defaultdict(list)
    incidents = defaultdict(Counter)
    rows = []
    first_compilations = {c: Counter() for c in CONDITIONS}
    for entry in sorted(args.corrida.glob("*/r*")):
        task = entry.parent.name
        observations = read(entry / "mediciones.json")
        errors = read(entry / "incidente.json")
        for condition, error in errors.items():
            incidents[condition][error["error"]] += 1
        costs = read(entry / "consumos.json").get("ramas", {})
        duration = read(entry / "duracion_bloque.json")
        paired = "C2" in observations and "C1" in observations
        if paired:
            task_pairs[task].append((observations["C2"], observations["C1"]))
        for condition in CONDITIONS:
            versions = observations.get(condition)
            cost = costs.get(condition, {})
            compiler = {key: cost.get(key) for key in ("llamadas_compilador", "segundos_compilador")}
            resources = cost.get("incremental", {})
            verbose = {
                "tarea": task, "repeticion": entry.name, "condicion": condition,
                "par_C1_C2": int(paired), "semilla": duration.get("semilla"),
                "segundos_bloque": duration.get("segundos"),
                "incidente": errors.get(condition, errors.get("generacion", {})).get("error", ""),
                **{key: resources.get(key) for key in
                   ("llamadas_modelo", "llamadas_con_tokens", "input_tokens", "output_tokens", "segundos_api")},
                **compiler,
            }
            initial = versions[0] if versions else {}
            final = versions[-1] if versions else {}
            first = first_compile(versions) if versions else None
            rows.append({**verbose, "estado_inicial": initial.get("estado"), "estado_final": final.get("estado"),
                         "pruebas_superadas": final.get("superadas"), "pruebas_total": final.get("total"),
                         "ediciones": len(versions) - 1 if versions else None,
                         "primera_compilacion_k": first})
            if versions:
                groups[condition].append(versions)
                if paired:
                    common[condition].append(versions)
                    first_compilations[condition]["sin_compilar" if first is None else str(first)] += 1

    def efficiency(v):
        first = first_compile(v)
        return k + 1 if first is None else first

    contrasts = {
        "H1_compilacion_pp": contrast(task_pairs, lambda v: int(v[-1]["compila"]), 100),
        "H2_pass1_pp": contrast(task_pairs, lambda v: int(v[-1]["estado"] == "OK"), 100),
        "H3_iteraciones_hasta_compilar": contrast(task_pairs, efficiency, 1),
    }
    ordered = sorted((v["p_exacto_bilateral_por_tarea"], name) for name, v in contrasts.items()
                     if v["p_exacto_bilateral_por_tarea"] is not None)
    previous = 0
    for rank, (p, name) in enumerate(ordered):
        previous = max(previous, min(1, p * (len(contrasts) - rank)))
        contrasts[name]["p_holm_tres_hipotesis"] = previous

    resource_fields = ("llamadas_modelo", "llamadas_con_tokens", "input_tokens", "output_tokens", "segundos_api",
                       "llamadas_compilador", "segundos_compilador")
    paired_costs = {}
    for condition in CONDITIONS:
        available = [row for row in rows if row["condicion"] == condition and row["par_C1_C2"]
                     and all(row[field] is not None for field in resource_fields)]
        paired_costs[condition] = {"bloques_con_telemetria": len(available)}
        if available:
            paired_costs[condition]["medias_por_bloque"] = {
                field: mean(row[field] for row in available) for field in resource_fields
            }
    references = read(args.corrida / "validacion_referencias.json")
    summary = {
        "K": k, "bloques_esperados": len(references) * config["repeticiones"],
        "bloques_con_registro": len(rows) // len(CONDITIONS),
        "pares_C1_C2": sum(map(len, task_pairs.values())), "tareas_con_pares": len(task_pairs),
        "por_condicion": {c: measure(v, k) for c, v in groups.items()},
        "pares_comunes": {c: measure(v, k) for c, v in common.items()},
        "primera_compilacion_en_pares": {c: dict(v) for c, v in first_compilations.items()},
        "incidentes": {c: dict(v) for c, v in incidents.items()},
        "consumo_incremental_en_pares": paired_costs,
        "contrastes_C2_menos_C1": contrasts,
    }
    save(args.corrida / "analisis_articulo.json", summary)
    if rows:
        with (args.corrida / "bloques_articulo.csv").open("w", encoding="utf-8-sig", newline="") as handle:
            writer = csv.DictWriter(handle, fieldnames=rows[0])
            writer.writeheader()
            writer.writerows(rows)
    print(f"Analizados {summary['pares_C1_C2']} pares, en {summary['tareas_con_pares']} tareas.")


if __name__ == "__main__":
    main()
