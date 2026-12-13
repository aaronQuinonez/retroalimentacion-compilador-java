# Tarea T12: clase `RepositorioProductosMemoria`

Entrega: un único archivo `RepositorioProductosMemoria.java` con `package tareas;` al inicio. Puedes usar cualquier clase de la biblioteca estándar de Java 21.

Implementa la clase pública `RepositorioProductosMemoria` en el paquete `tareas`, que implementa `Repositorio<Producto>` guardando los productos en memoria. El identificador de un producto es su código.

Documentación de los tipos del proyecto que debes usar (ya existen, están compilados en el paquete `proyecto.base` y NO debes reescribirlos; tu clase está en otro paquete, así que debes importarlos):
- `public final class Producto` — constructor `Producto(String codigo, String nombre, double precio)`; métodos `String getCodigo()`, `String getNombre()`, `double getPrecio()`. Dos productos son iguales (`equals`/`hashCode`) si tienen el mismo código.
- `public interface Repositorio<T>` — métodos `Optional<T> buscarPorId(String id)`, `List<T> listarTodos()`, `void guardar(T entidad) throws AccesoDatosException`.
- `public class AccesoDatosException extends Exception` (excepción comprobada) — constructor `AccesoDatosException(String mensaje)`.

Comportamiento requerido:
- `public RepositorioProductosMemoria()`: repositorio vacío.
- `guardar(Producto p)`: si `p` es null, o su código es null o está en blanco, lanza `AccesoDatosException`. Si ya existe un producto con ese código, lo reemplaza.
- `buscarPorId(String id)`: `Optional` vacío si no existe.
- `listarTodos()`: todos los productos ordenados por código (orden natural de `String`); la lista devuelta es una copia.
- Además: `public boolean eliminar(String codigo)` (devuelve `true` si existía) y `public int cantidad()`.
