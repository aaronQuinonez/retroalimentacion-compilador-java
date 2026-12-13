package tareas;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.NoSuchElementException;
public class PilaAcotadaTest {
    @Test(expected = IllegalArgumentException.class) public void capacidadInvalida() { new PilaAcotada<String>(0); }
    @Test public void ordenLifo() { PilaAcotada<Integer> p = new PilaAcotada<>(3); p.apilar(1); p.apilar(2); p.apilar(3); assertEquals(Integer.valueOf(3), p.desapilar()); assertEquals(Integer.valueOf(2), p.desapilar()); }
    @Test(expected = IllegalStateException.class) public void llena() { PilaAcotada<String> p = new PilaAcotada<>(1); p.apilar("a"); p.apilar("b"); }
    @Test(expected = NoSuchElementException.class) public void vaciaDesapilar() { new PilaAcotada<String>(2).desapilar(); }
    @Test(expected = NoSuchElementException.class) public void vaciaCima() { new PilaAcotada<String>(2).cima(); }
    @Test public void cimaNoQuita() { PilaAcotada<String> p = new PilaAcotada<>(2); p.apilar("x"); assertEquals("x", p.cima()); assertEquals(1, p.tamanio()); }
    @Test public void estados() { PilaAcotada<String> p = new PilaAcotada<>(2); assertTrue(p.estaVacia()); p.apilar("a"); p.apilar("b"); assertTrue(p.estaLlena()); assertFalse(p.estaVacia()); }
}
