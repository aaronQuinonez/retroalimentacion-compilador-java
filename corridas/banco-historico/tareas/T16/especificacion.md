# Tarea T16: clase `CalculadoraPedido`

Entrega: un único archivo `CalculadoraPedido.java` con `package tareas;` al inicio. Puedes usar cualquier clase de la biblioteca estándar de Java 21.

Implementa la clase pública `CalculadoraPedido` en el paquete `tareas`, que calcula los importes de un pedido.

Documentación de los tipos del proyecto que debes usar (ya existen, están compilados en el paquete `proyecto.base` y NO debes reescribirlos; tu clase está en otro paquete, así que debes importarlos):
- `public final class Producto` — constructor `Producto(String codigo, String nombre, double precio)`; métodos `String getCodigo()`, `String getNombre()`, `double getPrecio()`. Dos productos son iguales (`equals`/`hashCode`) si tienen el mismo código.
- `public final class Cliente` — constructor `Cliente(String id, String nombre, String correo)`; métodos `String getId()`, `String getNombre()`, `String getCorreo()`.
- `public final class LineaPedido` — constructor `LineaPedido(Producto producto, int cantidad)`; métodos `Producto getProducto()`, `int getCantidad()`, `double subtotal()` (precio por cantidad).
- `public class Pedido` — constructor `Pedido(String id, Cliente cliente)` (estado inicial `PENDIENTE`); métodos `String getId()`, `Cliente getCliente()`, `void agregarLinea(Producto producto, int cantidad)`, `List<LineaPedido> getLineas()` (no modificable), `EstadoPedido getEstado()`, `void setEstado(EstadoPedido estado)`.

API pública requerida (métodos de instancia; constructor público sin parámetros):
- `public double subtotal(Pedido pedido)`: suma de los subtotales de las líneas.
- `public double descuento(Pedido pedido)`: 5 % del subtotal si el subtotal es estrictamente mayor que 500; si no, 0.
- `public double impuesto(Pedido pedido)`: IGV del 18 % sobre (subtotal − descuento).
- `public double total(Pedido pedido)`: subtotal − descuento + impuesto, redondeado a 2 decimales con `Math.round(x * 100) / 100.0`.
- `public int unidades(Pedido pedido)`: suma de las cantidades de todas las líneas.
Si `pedido` es null, todos los métodos lanzan `IllegalArgumentException`.
