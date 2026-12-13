package tareas;
import org.junit.Test;
import static org.junit.Assert.*;
import proyecto.base.*;
import java.util.*;
public class ServicioRecordatoriosTest {
    final List<String> enviados = new ArrayList<>(); long ahora = 1000;
    final Notificador not = (d, m) -> enviados.add(d + "|" + m); final Reloj reloj = () -> ahora;
    @Test(expected = IllegalArgumentException.class) public void nulos() { new ServicioRecordatorios(null, reloj); }
    @Test(expected = IllegalArgumentException.class) public void mensajeVacio() { new ServicioRecordatorios(not, reloj).programar("a@x.pe", " ", 5); }
    @Test public void soloVencidos() { ServicioRecordatorios s = new ServicioRecordatorios(not, reloj); s.programar("a", "m1", 500); s.programar("b", "m2", 1000); s.programar("c", "m3", 1500); assertEquals(2, s.procesarPendientes()); assertEquals(1, s.pendientes()); assertEquals(Arrays.asList("a|m1", "b|m2"), enviados); }
    @Test public void ordenPorInstante() { ServicioRecordatorios s = new ServicioRecordatorios(not, reloj); s.programar("tarde", "m", 900); s.programar("temprano", "m", 100); s.programar("empate", "m", 900); s.procesarPendientes(); assertEquals(Arrays.asList("temprano|m", "tarde|m", "empate|m"), enviados); }
    @Test public void noReenvia() { ServicioRecordatorios s = new ServicioRecordatorios(not, reloj); s.programar("a", "m", 10); s.procesarPendientes(); assertEquals(0, s.procesarPendientes()); assertEquals(1, enviados.size()); }
    @Test public void avanzaReloj() { ServicioRecordatorios s = new ServicioRecordatorios(not, reloj); s.programar("a", "m", 2000); assertEquals(0, s.procesarPendientes()); ahora = 2500; assertEquals(1, s.procesarPendientes()); }
}
