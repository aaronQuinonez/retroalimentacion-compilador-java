# Tarea T14: clase `ServicioRecordatorios`

Entrega: un único archivo `ServicioRecordatorios.java` con `package tareas;` al inicio. Puedes usar cualquier clase de la biblioteca estándar de Java 21.

Implementa la clase pública `ServicioRecordatorios` en el paquete `tareas`, que programa recordatorios y los envía cuando llega su momento.

Documentación de los tipos del proyecto que debes usar (ya existen, están compilados en el paquete `proyecto.base` y NO debes reescribirlos; tu clase está en otro paquete, así que debes importarlos):
- `public interface Notificador` — método `void enviar(String destinatario, String mensaje)`.
- `public interface Reloj` — método `long ahoraEnMillis()`.

API pública requerida:
- `public ServicioRecordatorios(Notificador notificador, Reloj reloj)`: si alguno es null lanza `IllegalArgumentException`.
- `public void programar(String destinatario, String mensaje, long instanteMillis)`: si `destinatario` o `mensaje` son null o están en blanco lanza `IllegalArgumentException`.
- `public int procesarPendientes()`: envía, mediante el notificador, todos los recordatorios cuyo instante sea menor o igual que `reloj.ahoraEnMillis()`, en orden de instante ascendente (a igual instante, en el orden en que se programaron); los elimina de los pendientes y devuelve cuántos envió.
- `public int pendientes()`: cantidad de recordatorios aún no enviados.
