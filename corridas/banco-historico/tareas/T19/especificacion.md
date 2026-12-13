# Tarea T19: clase `InventarioAlmacen`

Entrega: un único archivo `InventarioAlmacen.java` con `package tareas;` al inicio. Puedes usar cualquier clase de la biblioteca estándar de Java 21.

Implementa la clase pública `InventarioAlmacen` en el paquete `tareas`, que controla el stock de productos registrados en un catálogo.

Documentación de los tipos del proyecto que debes usar (ya existen, están compilados en el paquete `proyecto.base` y NO debes reescribirlos; tu clase está en otro paquete, así que debes importarlos):
- `public final class Producto` — constructor `Producto(String codigo, String nombre, double precio)`; métodos `String getCodigo()`, `String getNombre()`, `double getPrecio()`. Dos productos son iguales (`equals`/`hashCode`) si tienen el mismo código.
- `public interface Repositorio<T>` — métodos `Optional<T> buscarPorId(String id)`, `List<T> listarTodos()`, `void guardar(T entidad) throws AccesoDatosException`.
- `public class AccesoDatosException extends Exception` (excepción comprobada) — constructor `AccesoDatosException(String mensaje)`.

API pública requerida:
- `public InventarioAlmacen(Repositorio<Producto> catalogo)`: si es null lanza `IllegalArgumentException`.
- `public void ingresar(String codigo, int cantidad)`: si `cantidad <= 0` lanza `IllegalArgumentException`; si el producto no existe en el catálogo (`buscarPorId`) lanza `java.util.NoSuchElementException`; si no, suma la cantidad al stock.
- `public void retirar(String codigo, int cantidad)`: si `cantidad <= 0` lanza `IllegalArgumentException`; si el stock disponible es menor que `cantidad` lanza `IllegalStateException` (sin cambiar el stock).
- `public int stock(String codigo)`: 0 si no hay registros.
- `public List<String> conStockBajo(int umbral)`: códigos de todos los productos del catálogo (`listarTodos`) cuyo stock sea estrictamente menor que `umbral`, ordenados alfabéticamente.
- `public double valorTotal()`: suma de stock por precio de todos los productos con stock.
