package tareas;
import org.junit.Test;
import static org.junit.Assert.*;
import proyecto.base.*;
import java.util.*;
public class GestorPedidosTest {
    final List<String> env = new ArrayList<>(); final Notificador not = (d, m) -> env.add(d + "|" + m);
    final Cliente ana = new Cliente("1", "Ana", "ana@x.pe");
    @Test public void flujoCompleto() { GestorPedidos g = new GestorPedidos(not); g.crear("P1", ana); g.cambiarEstado("P1", EstadoPedido.PAGADO); g.cambiarEstado("P1", EstadoPedido.ENVIADO); g.cambiarEstado("P1", EstadoPedido.ENTREGADO); assertEquals(Arrays.asList("ana@x.pe|Pedido P1: PAGADO", "ana@x.pe|Pedido P1: ENVIADO", "ana@x.pe|Pedido P1: ENTREGADO"), env); }
    @Test public void transicionInvalida() { GestorPedidos g = new GestorPedidos(not); Pedido p = g.crear("P1", ana); try { g.cambiarEstado("P1", EstadoPedido.ENVIADO); fail(); } catch (IllegalStateException e) { } assertEquals(EstadoPedido.PENDIENTE, p.getEstado()); assertTrue(env.isEmpty()); }
    @Test public void cancelar() { GestorPedidos g = new GestorPedidos(not); g.crear("P1", ana); g.cambiarEstado("P1", EstadoPedido.PAGADO); g.cambiarEstado("P1", EstadoPedido.CANCELADO); assertEquals(1, g.enEstado(EstadoPedido.CANCELADO).size()); }
    @Test(expected = IllegalStateException.class) public void noCancelarEntregado() { GestorPedidos g = new GestorPedidos(not); g.crear("P1", ana); g.cambiarEstado("P1", EstadoPedido.PAGADO); g.cambiarEstado("P1", EstadoPedido.ENVIADO); g.cambiarEstado("P1", EstadoPedido.ENTREGADO); g.cambiarEstado("P1", EstadoPedido.CANCELADO); }
    @Test(expected = NoSuchElementException.class) public void inexistente() { new GestorPedidos(not).cambiarEstado("X", EstadoPedido.PAGADO); }
    @Test(expected = IllegalStateException.class) public void duplicado() { GestorPedidos g = new GestorPedidos(not); g.crear("P1", ana); g.crear("P1", ana); }
    @Test public void enEstadoOrden() { GestorPedidos g = new GestorPedidos(not); g.crear("P2", ana); g.crear("P1", ana); List<Pedido> l = g.enEstado(EstadoPedido.PENDIENTE); assertEquals("P2", l.get(0).getId()); assertEquals("P1", l.get(1).getId()); }
}
