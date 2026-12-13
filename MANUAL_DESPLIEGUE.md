# Manual de despliegue y reproducción

El proyecto se ejecuta localmente. Ollama realiza la inferencia y Docker ejecuta Java 21. Para verificar el análisis ya publicado solo se necesita Python. Todos los comandos parten de la raíz del repositorio.

## 1. Preparar el entorno

- Instala [Python 3.10 o posterior](https://www.python.org/downloads/), [Docker](https://docs.docker.com/get-started/get-docker/), [Ollama](https://ollama.com/download) y [Maven](https://maven.apache.org/install.html). En Windows, inicia Docker Desktop con contenedores Linux. En Linux, comprueba que tu usuario tenga acceso al servicio de Docker.
- Maven descarga los JAR de JUnit y Hamcrest y requiere Java. Instala un JDK 21 local si también vas a ejecutar PIT.
- Inicia Ollama. Si lo instalaste como servicio, debe estar disponible en `http://127.0.0.1:11434`. En una instalación manual, puedes iniciarlo en otra terminal con `ollama serve`.
- Reserva espacio para la imagen Docker, el modelo y las salidas. El ensayo corto original usó Ollama 0.40.21 y Qwen2.5-Coder 7B Q4_K_M. Anota la versión de Ollama, el identificador del modelo, el sistema operativo, la RAM, la GPU y la hora de inicio de tu réplica.

```text
docker pull eclipse-temurin:21-jdk
ollama pull qwen2.5-coder:7b
ollama --version
ollama list
ollama show qwen2.5-coder:7b
mvn -q dependency:get -Dartifact=junit:junit:4.13.2
mvn -q dependency:get -Dartifact=org.hamcrest:hamcrest:3.0
```

Comprueba que `ollama show` indique la cuantización Q4_K_M. El arnés registra el ID real de la imagen Docker y las huellas de los JAR. Compara esos valores con [la configuración de la corrida publicada](datos/ensayo-7b-corto/configuracion.json) si necesitas comprobar la coincidencia exacta de los artefactos.

## 2. Validar las referencias y ejecutar el ensayo corto

La validación debe registrar 12 referencias válidas y 78 pruebas JUnit superadas. Esta fase puede completarse sin consultar el modelo. Cada bloque del ensayo posterior usa la misma generación inicial para C0, C1 y C2. Los diagnósticos de `javac` solo llegan a C2. Las pruebas se ejecutan en el contenedor sin acceso a red y sus resultados no se envían a Ollama.

**Linux o macOS con Bash**

```bash
junit="$HOME/.m2/repository/junit/junit/4.13.2/junit-4.13.2.jar"
hamcrest="$HOME/.m2/repository/org/hamcrest/hamcrest/3.0/hamcrest-3.0.jar"
tareas="T03,T12,T04,T14,T05,T16,T07,T17,T08,T18,T10,T19"
marca="$(date +%Y%m%d-%H%M%S)"
salida="reproduccion/ensayo-7b-$marca"

python3 -X utf8 revision_experimental/repetir.py \
  --banco corridas/banco-evaluacion --junit "$junit" --hamcrest "$hamcrest" \
  --modo ensayo --proveedor ollama --modelo qwen2.5-coder:7b \
  --solo-validar --salida "reproduccion/validacion-7b-$marca"

python3 -X utf8 revision_experimental/repetir.py \
  --banco corridas/banco-evaluacion --junit "$junit" --hamcrest "$hamcrest" \
  --modo ensayo --proveedor ollama --modelo qwen2.5-coder:7b \
  --tareas "$tareas" --repeticiones 2 --orden-rondas --max-ediciones 2 \
  --max-tokens 4096 --temperatura 0.2 --semilla 20261211 \
  --veredicto-flexible --limite-minutos 240 --salida "$salida"

python3 -X utf8 revision_experimental/analizar_ensayo_corto.py "$salida"
```

**Windows con PowerShell**

```powershell
$junit = "$env:USERPROFILE/.m2/repository/junit/junit/4.13.2/junit-4.13.2.jar"
$hamcrest = "$env:USERPROFILE/.m2/repository/org/hamcrest/hamcrest/3.0/hamcrest-3.0.jar"
$tareas = 'T03,T12,T04,T14,T05,T16,T07,T17,T08,T18,T10,T19'
$marca = Get-Date -Format 'yyyyMMdd-HHmmss'
$salida = "reproduccion/ensayo-7b-$marca"
$opciones = @('--banco', 'corridas/banco-evaluacion', '--junit', $junit,
  '--hamcrest', $hamcrest, '--modo', 'ensayo', '--proveedor', 'ollama',
  '--modelo', 'qwen2.5-coder:7b')

python -X utf8 revision_experimental/repetir.py @opciones --solo-validar --salida "reproduccion/validacion-7b-$marca"

python -X utf8 revision_experimental/repetir.py @opciones `
  --tareas $tareas --repeticiones 2 --orden-rondas --max-ediciones 2 `
  --max-tokens 4096 --temperatura 0.2 --semilla 20261211 `
  --veredicto-flexible --limite-minutos 240 --salida $salida

python -X utf8 revision_experimental/analizar_ensayo_corto.py $salida
```

El tope de 240 minutos impide iniciar nuevos bloques al cumplirse el plazo. El bloque activo puede terminar después. Conserva la configuración, el resumen y los incidentes de cada corrida. Si hay resultados incompletos, registra el número de bloques iniciados, evaluables y comparables. Guarda cualquier nueva corrida en un directorio distinto.

## 3. Regenerar el análisis del ensayo publicado

Sin Docker ni Ollama, ejecuta este comando sobre una copia local del repositorio. En Windows, usa `python` en lugar de `python3`.

```bash
python3 -X utf8 revision_experimental/analizar_ensayo_corto.py datos/ensayo-7b-corto
```

Se regeneran `analisis_articulo.json` y `bloques_articulo.csv`. Comprueba que el análisis registre 24 bloques y 21 pares. Para H2, el contraste por tarea da un valor `p` ajustado por Holm de 1,00. En H1 y H3 todas las diferencias fueron cero y se omitió el valor `p`. Los archivos del ensayo registran por bloque el resultado de compilación, las pruebas superadas, las ediciones, los incidentes, las llamadas, los tokens y los tiempos.

## 4. Repetir la validación con PIT 1.17.4

Comprueba con `mvn -version` que Maven utiliza Java 21. La primera ejecución requiere acceso a Maven Central. PIT analiza las clases de referencia del banco de 20 tareas. Esta fase no utiliza Ollama.

```bash
python3 -X utf8 revision_experimental/preparar_pit.py corridas/banco-historico reproduccion/pit-original
mvn -f reproduccion/pit-original/pom.xml test-compile org.pitest:pitest-maven:1.17.4:mutationCoverage

python3 -X utf8 revision_experimental/preparar_pit.py corridas/banco-historico reproduccion/pit-suplemento --suplementaria revision_experimental/suplemento/FraccionSignoTest.java
mvn -f reproduccion/pit-suplemento/pom.xml test-compile org.pitest:pitest-maven:1.17.4:mutationCoverage
```

Busca el XML en `target/pit-reports/mutations.xml` dentro de cada proyecto generado. El estudio registró 326 mutantes eliminados y 4 marcados por tiempo agotado, para 330 detecciones de 366 en cada variante. Los [informes archivados](datos/pit) permiten verificar los conteos originales.

## 5. Compilar el manuscrito

Instala una distribución LaTeX con `pdflatex`, los paquetes que usa el preámbulo y las fuentes T1. La clase IEEEtran se incluye junto al manuscrito. Desde la raíz, ejecuta dos veces:

```bash
pdflatex -interaction=nonstopmode -halt-on-error articulo_2.tex
pdflatex -interaction=nonstopmode -halt-on-error articulo_2.tex
```

El resultado se genera en `articulo_2.pdf`.
