# Tarea T18: clase `HistorialEventos`

Entrega: un único archivo `HistorialEventos.java` con `package tareas;` al inicio. Puedes usar cualquier clase de la biblioteca estándar de Java 21.

Implementa la clase pública `HistorialEventos` en el paquete `tareas`, que registra eventos con la marca de tiempo que da un reloj inyectado.

Documentación de los tipos del proyecto que debes usar (ya existen, están compilados en el paquete `proyecto.base` y NO debes reescribirlos; tu clase está en otro paquete, así que debes importarlos):
- `public interface Reloj` — método `long ahoraEnMillis()`.

API pública requerida:
- `public HistorialEventos(Reloj reloj, int capacidadMaxima)`: si `reloj` es null o `capacidadMaxima <= 0` lanza `IllegalArgumentException`. Cuando se supera la capacidad, se descarta el evento más antiguo.
- `public void registrar(String descripcion)`: si es null o está en blanco lanza `IllegalArgumentException`; guarda el evento con `reloj.ahoraEnMillis()`.
- `public List<String> ultimos(int n)`: los `n` eventos más recientes, del más reciente al más antiguo, con el formato `"<millis>:<descripcion>"` (por ejemplo `"1000:inicio"`). Si hay menos de `n`, devuelve todos. Si `n < 0` lanza `IllegalArgumentException`.
- `public int contarDesde(long instanteMillis)`: cantidad de eventos guardados con marca de tiempo mayor o igual que `instanteMillis`.
- `public int tamanio()`
