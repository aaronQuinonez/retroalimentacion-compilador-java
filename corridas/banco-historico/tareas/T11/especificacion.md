# Tarea T11: clase `CarritoCompras`

Entrega: un único archivo `CarritoCompras.java` con `package tareas;` al inicio. Puedes usar cualquier clase de la biblioteca estándar de Java 21.

Implementa la clase pública `CarritoCompras` en el paquete `tareas`, que acumula productos y cantidades.

Documentación de los tipos del proyecto que debes usar (ya existen, están compilados en el paquete `proyecto.base` y NO debes reescribirlos; tu clase está en otro paquete, así que debes importarlos):
- `public final class Producto` — constructor `Producto(String codigo, String nombre, double precio)`; métodos `String getCodigo()`, `String getNombre()`, `double getPrecio()`. Dos productos son iguales (`equals`/`hashCode`) si tienen el mismo código.

API pública requerida:
- `public void agregar(Producto producto, int cantidad)`: si `producto` es null o `cantidad <= 0` lanza `IllegalArgumentException`. Si el producto (mismo código) ya está en el carrito, suma la cantidad.
- `public boolean quitar(String codigo)`: elimina por completo el producto con ese código; devuelve `true` si estaba.
- `public int cantidadDe(String codigo)`: 0 si no está.
- `public double subtotal()`: suma de precio por cantidad.
- `public void aplicarDescuento(double porcentaje)`: fija un descuento global; si `porcentaje < 0` o `porcentaje > 100` lanza `IllegalArgumentException`. Un nuevo llamado reemplaza al anterior.
- `public double total()`: subtotal menos el descuento vigente.
- `public int cantidadProductosDistintos()`
