# Tarea T20: clase `GestorPedidos`

Entrega: un único archivo `GestorPedidos.java` con `package tareas;` al inicio. Puedes usar cualquier clase de la biblioteca estándar de Java 21.

Implementa la clase pública `GestorPedidos` en el paquete `tareas`, que administra pedidos y su ciclo de vida, y notifica a los clientes cada cambio de estado.

Documentación de los tipos del proyecto que debes usar (ya existen, están compilados en el paquete `proyecto.base` y NO debes reescribirlos; tu clase está en otro paquete, así que debes importarlos):
- `public final class Cliente` — constructor `Cliente(String id, String nombre, String correo)`; métodos `String getId()`, `String getNombre()`, `String getCorreo()`.
- `public class Pedido` — constructor `Pedido(String id, Cliente cliente)` (estado inicial `PENDIENTE`); métodos `String getId()`, `Cliente getCliente()`, `void agregarLinea(Producto producto, int cantidad)`, `List<LineaPedido> getLineas()` (no modificable), `EstadoPedido getEstado()`, `void setEstado(EstadoPedido estado)`.
- `public enum EstadoPedido { PENDIENTE, PAGADO, ENVIADO, ENTREGADO, CANCELADO }`.
- `public interface Notificador` — método `void enviar(String destinatario, String mensaje)`.

Transiciones válidas: `PENDIENTE → PAGADO`, `PAGADO → ENVIADO`, `ENVIADO → ENTREGADO`, y de `PENDIENTE`, `PAGADO` o `ENVIADO` a `CANCELADO`. Cualquier otra es inválida.

API pública requerida:
- `public GestorPedidos(Notificador notificador)`: si es null lanza `IllegalArgumentException`.
- `public Pedido crear(String id, Cliente cliente)`: crea y registra un pedido nuevo; si el id ya existe lanza `IllegalStateException`; si `id` o `cliente` son null lanza `IllegalArgumentException`.
- `public void cambiarEstado(String id, EstadoPedido nuevo)`: si el pedido no existe lanza `java.util.NoSuchElementException`; si la transición es inválida lanza `IllegalStateException` sin cambiar el estado ni notificar. Si es válida, cambia el estado y envía al correo del cliente el mensaje `"Pedido <id>: <NUEVO_ESTADO>"` (por ejemplo `"Pedido P1: PAGADO"`).
- `public List<Pedido> enEstado(EstadoPedido estado)`: pedidos en ese estado, en orden de creación.
