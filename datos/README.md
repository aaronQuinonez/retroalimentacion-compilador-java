# Datos del estudio

| Carpeta | Evidencia |
| --- | --- |
| [Piloto Qwen 3B](piloto-qwen2.5-coder-3b-instruct-q4_K_M) y [piloto DeepSeek 1.3B](piloto-deepseek-coder-1.3b-instruct) | Registros originales del primer piloto. La [reevaluación local archivada](reevaluacion_piloto.json) guarda sus mediciones sobre las respuestas extraídas. |
| [Segunda calibración](calibracion-qwen-original) | Calibración con Qwen 3B sobre 8 tareas. Se registraron 12 fallos iniciales de compilación en 24 bloques. |
| [Ensayo Qwen 3B](ensayo-qwen) | 36 bloques iniciados, 17 comunes a C1 y C2. Los resultados se interpretan de forma descriptiva. |
| [Ensayo exploratorio Qwen 7B](ensayo-7b-exploratorio) | Se iniciaron 18 de 36 bloques previstos antes de interrumpir el ensayo por memoria. Nueve bloques fueron comparables. La carpeta `registros/` contiene el resumen descriptivo y el contraste contextual con 3B sobre las mismas tareas. |
| [Ensayo corto Qwen 7B](ensayo-7b-corto) | Corrida final de 24 bloques iniciados y 21 pares evaluables. El análisis agrupa por tarea y aplica la corrección de Holm. |
| [PIT](pit) | XML y resúmenes de ambas suites. Las 132 pruebas originales y la variante con una prueba adicional detectaron 330 de 366 mutantes en cada caso. |

`Txx/rN` y `Pxx/rN` identifican la tarea y la repetición. Los archivos `mediciones.json` contienen las evaluaciones de las versiones registradas. `consumos.json` recoge la telemetría. `incidente.json` documenta las ramas sin medición evaluable. Cuando existe, `duracion_bloque.json` registra la duración y la semilla del bloque.

Las configuraciones conservan parámetros y huellas de los insumos. Los campos que apuntaban a ubicaciones locales se adaptaron a rutas relativas. Los datos publicados son registros estructurados de medición e incluyen el estado de las ramas incompletas. El ensayo corto empleó la versión del arnés de esta entrega, con lectura flexible de veredictos explícitos en encabezados Markdown.
