# Tarea T07: clase `AgendaContactos`

Entrega: un único archivo `AgendaContactos.java` con `package tareas;` al inicio. Puedes usar cualquier clase de la biblioteca estándar de Java 21.

Implementa la clase pública `AgendaContactos` en el paquete `tareas`, que almacena contactos (nombre y teléfono). Los nombres son únicos y se comparan sin distinguir mayúsculas de minúsculas, pero se conservan tal como se registraron.

API pública requerida:
- `public void agregar(String nombre, String telefono)`: si el nombre o el teléfono son null o están en blanco, o si el teléfono no consta solo de dígitos (al menos 6), lanza `IllegalArgumentException`. Si ya existe un contacto con ese nombre, lanza `IllegalStateException`.
- `public Optional<String> telefonoDe(String nombre)`
- `public boolean eliminar(String nombre)`: devuelve `true` si existía.
- `public List<String> buscarPorPrefijo(String prefijo)`: nombres (tal como se registraron) que empiezan por el prefijo, sin distinguir mayúsculas, ordenados alfabéticamente sin distinguir mayúsculas (`String.CASE_INSENSITIVE_ORDER`).
- `public int cantidad()`
