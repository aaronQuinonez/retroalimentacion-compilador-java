package tareas;
import org.junit.Test;
import static org.junit.Assert.*;
public class FraccionTest {
    @Test(expected = ArithmeticException.class) public void denominadorCero() { new Fraccion(1, 0); }
    @Test public void normaliza() { Fraccion f = new Fraccion(6, -8); assertEquals(-3, f.getNumerador()); assertEquals(4, f.getDenominador()); assertEquals("-3/4", f.toString()); }
    @Test public void ceroYEnteros() { assertEquals("0", new Fraccion(0, 5).toString()); assertEquals(1, new Fraccion(0, -5).getDenominador()); assertEquals("5", new Fraccion(10, 2).toString()); }
    @Test public void operaciones() { Fraccion a = new Fraccion(1, 2), b = new Fraccion(1, 3); assertEquals(new Fraccion(5, 6), a.sumar(b)); assertEquals(new Fraccion(1, 6), a.restar(b)); assertEquals(new Fraccion(1, 6), a.multiplicar(b)); assertEquals(new Fraccion(3, 2), a.dividir(b)); }
    @Test(expected = ArithmeticException.class) public void dividirPorCero() { new Fraccion(1, 2).dividir(new Fraccion(0, 3)); }
    @Test public void igualdadYHash() { assertEquals(new Fraccion(1, 2), new Fraccion(2, 4)); assertEquals(new Fraccion(1, 2).hashCode(), new Fraccion(2, 4).hashCode()); }
    @Test public void comparacion() { assertTrue(new Fraccion(1, 3).compareTo(new Fraccion(1, 2)) < 0); assertEquals(0, new Fraccion(2, 4).compareTo(new Fraccion(1, 2))); assertTrue(new Fraccion(-1, 2).compareTo(new Fraccion(-2, 3)) > 0); }
}
