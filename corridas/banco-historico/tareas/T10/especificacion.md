# Tarea T10: clase `ColaPrioridadTareas`

Entrega: un único archivo `ColaPrioridadTareas.java` con `package tareas;` al inicio. Puedes usar cualquier clase de la biblioteca estándar de Java 21.

Implementa la clase pública `ColaPrioridadTareas` en el paquete `tareas`, que ordena tareas por prioridad.

Cada tarea tiene un nombre y una prioridad entera; un número mayor indica mayor prioridad. A igual prioridad, sale primero la que se agregó antes (FIFO).

API pública requerida:
- `public void agregar(String nombre, int prioridad)`: si `nombre` es null o está en blanco lanza `IllegalArgumentException`.
- `public String siguiente()`: quita y devuelve el nombre de la tarea de mayor prioridad; si está vacía lanza `java.util.NoSuchElementException`.
- `public String verSiguiente()`: como `siguiente` pero sin quitarla.
- `public boolean estaVacia()`, `public int tamanio()`
- `public List<String> pendientesEnOrden()`: nombres de todas las tareas en el orden en que saldrían, sin modificar la cola.
