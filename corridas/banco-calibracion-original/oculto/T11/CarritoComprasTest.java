package tareas;
import org.junit.Test;
import static org.junit.Assert.*;
import proyecto.base.Producto;
public class CarritoComprasTest {
    private final Producto lapiz = new Producto("P1", "Lapiz", 2.5), cuaderno = new Producto("P2", "Cuaderno", 10);
    @Test public void subtotal() { CarritoCompras c = new CarritoCompras(); c.agregar(lapiz, 4); c.agregar(cuaderno, 1); assertEquals(20.0, c.subtotal(), 1e-9); }
    @Test public void acumulaMismoProducto() { CarritoCompras c = new CarritoCompras(); c.agregar(lapiz, 1); c.agregar(new Producto("P1", "Lapiz", 2.5), 2); assertEquals(3, c.cantidadDe("P1")); assertEquals(1, c.cantidadProductosDistintos()); }
    @Test(expected = IllegalArgumentException.class) public void cantidadInvalida() { new CarritoCompras().agregar(lapiz, 0); }
    @Test public void quitar() { CarritoCompras c = new CarritoCompras(); c.agregar(lapiz, 1); assertTrue(c.quitar("P1")); assertFalse(c.quitar("P1")); assertEquals(0, c.cantidadDe("P1")); assertEquals(0.0, c.subtotal(), 1e-9); }
    @Test public void descuento() { CarritoCompras c = new CarritoCompras(); c.agregar(cuaderno, 2); c.aplicarDescuento(10); assertEquals(18.0, c.total(), 1e-9); c.aplicarDescuento(50); assertEquals(10.0, c.total(), 1e-9); }
    @Test(expected = IllegalArgumentException.class) public void descuentoInvalido() { new CarritoCompras().aplicarDescuento(120); }
}
