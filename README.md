# Influencia de la retroalimentación del compilador en la corrección del código generado por agentes basados en modelos de lenguaje

Material complementario del artículo. El estudio compara la generación directa (C0), la autorreflexión textual (C1) y la retroalimentación de `javac` (C2) sobre clases Java. Los ensayos comparativos emplean Qwen2.5-Coder 3B y 7B en Ollama. DeepSeek Coder 1.3B se usó en el primer piloto.

| Material | Contenido |
| --- | --- |
| Artículo final | [PDF](articulo.pdf), [Word editable](articulo.docx) y [fuente LaTeX](articulo.tex) con la clase [IEEEtran](IEEEtran.cls). |
| [Manual de despliegue y reproducción](MANUAL_DESPLIEGUE.md) | Instalación, validación de referencias, ensayo corto con 7B, análisis y PIT. |
| [Banco completo](corridas/banco-historico) | 20 tareas Java y 132 pruebas JUnit. |
| [Banco de evaluación](corridas/banco-evaluacion) | 12 tareas y 78 pruebas, usadas en los ensayos comparativos. |
| [Banco de segunda calibración](corridas/banco-calibracion-original) | Las 8 tareas restantes y sus 54 pruebas. |
| [Banco del primer piloto](revision_experimental/banco_piloto) | Especificaciones, referencias y pruebas de P01–P04. |
| [Arnés y scripts](revision_experimental) | Ejecución del experimento, análisis del ensayo corto y preparación de PIT. |
| [Datos del estudio](datos) | Configuraciones, métricas por bloque, incidentes, resúmenes y resultados de mutación. |

Para consultar los resultados sin descargar modelos, abre el [análisis del ensayo corto 7B](datos/ensayo-7b-corto/analisis_articulo.json) o su [tabla por bloque](datos/ensayo-7b-corto/bloques_articulo.csv). Consulta [la descripción de los datos](datos/README.md) para identificar cada corrida y sus desviaciones.
