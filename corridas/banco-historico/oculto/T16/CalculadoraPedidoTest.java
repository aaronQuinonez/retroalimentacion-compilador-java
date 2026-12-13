package tareas;
import org.junit.Test;
import static org.junit.Assert.*;
import proyecto.base.*;
public class CalculadoraPedidoTest {
    private final CalculadoraPedido c = new CalculadoraPedido();
    private Pedido pedido(double precio, int cant) { Pedido p = new Pedido("X1", new Cliente("1", "Ana", "a@b.pe")); p.agregarLinea(new Producto("A", "a", precio), cant); return p; }
    @Test public void sinDescuento() { Pedido p = pedido(100, 2); assertEquals(200.0, c.subtotal(p), 1e-9); assertEquals(0.0, c.descuento(p), 1e-9); assertEquals(36.0, c.impuesto(p), 1e-9); assertEquals(236.0, c.total(p), 1e-9); }
    @Test public void conDescuento() { Pedido p = pedido(300, 2); assertEquals(30.0, c.descuento(p), 1e-9); assertEquals(102.6, c.impuesto(p), 1e-9); assertEquals(672.6, c.total(p), 1e-9); }
    @Test public void limiteExacto() { assertEquals(0.0, c.descuento(pedido(250, 2)), 1e-9); }
    @Test public void redondeo() { assertEquals(3.92, c.total(pedido(3.32, 1)), 1e-9); }
    @Test public void unidades() { Pedido p = pedido(1, 3); p.agregarLinea(new Producto("B", "b", 2), 4); assertEquals(7, c.unidades(p)); }
    @Test(expected = IllegalArgumentException.class) public void nulo() { c.total(null); }
    @Test public void vacio() { Pedido p = new Pedido("X", new Cliente("1", "A", "a@b.pe")); assertEquals(0.0, c.total(p), 1e-9); }
}
