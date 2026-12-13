# Tarea T15: clase `ValidadorCliente`

Entrega: un único archivo `ValidadorCliente.java` con `package tareas;` al inicio. Puedes usar cualquier clase de la biblioteca estándar de Java 21.

Implementa la clase pública `ValidadorCliente` en el paquete `tareas`, que implementa `Validador<Cliente>`.

Documentación de los tipos del proyecto que debes usar (ya existen, están compilados en el paquete `proyecto.base` y NO debes reescribirlos; tu clase está en otro paquete, así que debes importarlos):
- `public final class Cliente` — constructor `Cliente(String id, String nombre, String correo)`; métodos `String getId()`, `String getNombre()`, `String getCorreo()`.
- `public interface Validador<T>` — método `ResultadoValidacion validar(T valor)`.
- `public final class ResultadoValidacion` — constructor `ResultadoValidacion(List<String> errores)`; métodos `boolean esValido()` (verdadero si no hay errores) y `List<String> getErrores()`.

Reglas (se evalúan todas y se acumulan los mensajes, en este orden y con estos textos exactos):
1. `"id requerido"` si el id es null o está en blanco.
2. `"nombre muy corto"` si el nombre es null o, sin espacios iniciales y finales (`trim`), tiene menos de 2 caracteres.
3. `"correo invalido"` si el correo es null, no contiene exactamente un `@`, o la parte posterior al `@` no contiene un punto que no esté ni al inicio ni al final de esa parte.

Si el `Cliente` recibido es null, el resultado contiene el único error `"cliente nulo"`. El método `validar` devuelve un `ResultadoValidacion` con la lista de errores (vacía si es válido).
