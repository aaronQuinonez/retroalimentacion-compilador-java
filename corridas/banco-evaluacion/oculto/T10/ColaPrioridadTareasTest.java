package tareas;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.*;
public class ColaPrioridadTareasTest {
    @Test public void ordenPorPrioridad() { ColaPrioridadTareas c = new ColaPrioridadTareas(); c.agregar("baja", 1); c.agregar("alta", 9); c.agregar("media", 5); assertEquals("alta", c.siguiente()); assertEquals("media", c.siguiente()); }
    @Test public void empateFifo() { ColaPrioridadTareas c = new ColaPrioridadTareas(); c.agregar("a", 3); c.agregar("b", 3); c.agregar("c", 3); assertEquals(Arrays.asList("a", "b", "c"), c.pendientesEnOrden()); assertEquals("a", c.siguiente()); }
    @Test public void verNoQuita() { ColaPrioridadTareas c = new ColaPrioridadTareas(); c.agregar("x", 1); assertEquals("x", c.verSiguiente()); assertEquals(1, c.tamanio()); }
    @Test(expected = NoSuchElementException.class) public void vacia() { new ColaPrioridadTareas().siguiente(); }
    @Test(expected = IllegalArgumentException.class) public void nombreInvalido() { new ColaPrioridadTareas().agregar(" ", 1); }
    @Test public void pendientesNoModifica() { ColaPrioridadTareas c = new ColaPrioridadTareas(); c.agregar("a", 1); c.agregar("b", 2); c.pendientesEnOrden(); assertEquals(2, c.tamanio()); assertEquals("b", c.siguiente()); }
    @Test public void prioridadesNegativas() { ColaPrioridadTareas c = new ColaPrioridadTareas(); c.agregar("n", -5); c.agregar("z", 0); assertEquals(Arrays.asList("z", "n"), c.pendientesEnOrden()); }
}
