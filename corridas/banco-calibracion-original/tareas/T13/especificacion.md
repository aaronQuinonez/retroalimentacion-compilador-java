# Tarea T13: clase `ServicioCatalogo`

Entrega: un único archivo `ServicioCatalogo.java` con `package tareas;` al inicio. Puedes usar cualquier clase de la biblioteca estándar de Java 21.

Implementa la clase pública `ServicioCatalogo` en el paquete `tareas`, un servicio de consulta y registro de productos que delega el almacenamiento en un repositorio recibido por constructor.

Documentación de los tipos del proyecto que debes usar (ya existen, están compilados en el paquete `proyecto.base` y NO debes reescribirlos; tu clase está en otro paquete, así que debes importarlos):
- `public final class Producto` — constructor `Producto(String codigo, String nombre, double precio)`; métodos `String getCodigo()`, `String getNombre()`, `double getPrecio()`. Dos productos son iguales (`equals`/`hashCode`) si tienen el mismo código.
- `public interface Repositorio<T>` — métodos `Optional<T> buscarPorId(String id)`, `List<T> listarTodos()`, `void guardar(T entidad) throws AccesoDatosException`.
- `public class AccesoDatosException extends Exception` (excepción comprobada) — constructor `AccesoDatosException(String mensaje)`.

API pública requerida:
- `public ServicioCatalogo(Repositorio<Producto> repositorio)`: si es null lanza `IllegalArgumentException`.
- `public Optional<Double> precioDe(String codigo)`: precio del producto o `Optional` vacío si no existe.
- `public List<Producto> masBaratos(int n)`: los `n` productos de menor precio, de menor a mayor (a igual precio, por código ascendente). Si `n < 0` lanza `IllegalArgumentException`.
- `public void registrar(Producto producto)`: si `producto.getPrecio() < 0` lanza `IllegalArgumentException` sin llamar al repositorio. En otro caso lo guarda en el repositorio; si el repositorio lanza `AccesoDatosException`, el método debe lanzar `IllegalStateException` con esa excepción como causa. Este método NO declara excepciones comprobadas.
- `public double precioPromedio()`: promedio de los precios de todos los productos; 0.0 si no hay ninguno.
