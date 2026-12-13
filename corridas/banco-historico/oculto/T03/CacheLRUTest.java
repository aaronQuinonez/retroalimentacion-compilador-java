package tareas;
import org.junit.Test;
import static org.junit.Assert.*;
public class CacheLRUTest {
    @Test(expected = IllegalArgumentException.class) public void capacidadInvalida() { new CacheLRU<String, Integer>(0); }
    @Test public void obtenerAusente() { assertNull(new CacheLRU<String, Integer>(2).obtener("x")); }
    @Test public void expulsaMasAntigua() { CacheLRU<String, Integer> c = new CacheLRU<>(2); c.poner("a", 1); c.poner("b", 2); c.poner("c", 3); assertFalse(c.contiene("a")); assertTrue(c.contiene("b")); assertTrue(c.contiene("c")); }
    @Test public void obtenerRenuevaUso() { CacheLRU<String, Integer> c = new CacheLRU<>(2); c.poner("a", 1); c.poner("b", 2); c.obtener("a"); c.poner("c", 3); assertTrue(c.contiene("a")); assertFalse(c.contiene("b")); }
    @Test public void reemplazoNoCreceNiExpulsa() { CacheLRU<String, Integer> c = new CacheLRU<>(2); c.poner("a", 1); c.poner("b", 2); c.poner("a", 9); assertEquals(2, c.tamanio()); assertEquals(Integer.valueOf(9), c.obtener("a")); assertTrue(c.contiene("b")); }
    @Test public void reemplazoRenuevaUso() { CacheLRU<String, Integer> c = new CacheLRU<>(2); c.poner("a", 1); c.poner("b", 2); c.poner("a", 3); c.poner("c", 4); assertTrue(c.contiene("a")); assertFalse(c.contiene("b")); }
}
