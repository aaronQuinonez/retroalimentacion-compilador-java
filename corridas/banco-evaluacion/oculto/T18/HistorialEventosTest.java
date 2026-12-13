package tareas;
import org.junit.Test;
import static org.junit.Assert.*;
import proyecto.base.Reloj;
import java.util.*;
public class HistorialEventosTest {
    long ahora = 1000; final Reloj reloj = () -> ahora;
    @Test(expected = IllegalArgumentException.class) public void capacidadInvalida() { new HistorialEventos(reloj, 0); }
    @Test public void ultimosOrden() { HistorialEventos h = new HistorialEventos(reloj, 10); h.registrar("a"); ahora = 2000; h.registrar("b"); ahora = 3000; h.registrar("c"); assertEquals(Arrays.asList("3000:c", "2000:b"), h.ultimos(2)); assertEquals(3, h.ultimos(9).size()); }
    @Test public void capacidad() { HistorialEventos h = new HistorialEventos(reloj, 2); h.registrar("a"); h.registrar("b"); h.registrar("c"); assertEquals(2, h.tamanio()); assertEquals(Arrays.asList("1000:c", "1000:b"), h.ultimos(5)); }
    @Test public void contarDesde() { HistorialEventos h = new HistorialEventos(reloj, 10); h.registrar("a"); ahora = 5000; h.registrar("b"); assertEquals(1, h.contarDesde(5000)); assertEquals(2, h.contarDesde(0)); assertEquals(0, h.contarDesde(5001)); }
    @Test(expected = IllegalArgumentException.class) public void descripcionVacia() { new HistorialEventos(reloj, 1).registrar(""); }
    @Test(expected = IllegalArgumentException.class) public void nNegativo() { new HistorialEventos(reloj, 1).ultimos(-1); }
}
