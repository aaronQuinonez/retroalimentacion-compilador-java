package tareas;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.*;
public class AgendaContactosTest {
    @Test public void agregarYConsultar() { AgendaContactos a = new AgendaContactos(); a.agregar("Ana", "959123456"); assertEquals(Optional.of("959123456"), a.telefonoDe("ANA")); assertEquals(1, a.cantidad()); }
    @Test(expected = IllegalStateException.class) public void duplicado() { AgendaContactos a = new AgendaContactos(); a.agregar("Ana", "959123456"); a.agregar("ana", "111111"); }
    @Test(expected = IllegalArgumentException.class) public void telefonoInvalido() { new AgendaContactos().agregar("Ana", "95-12"); }
    @Test(expected = IllegalArgumentException.class) public void telefonoCorto() { new AgendaContactos().agregar("Ana", "12345"); }
    @Test public void eliminar() { AgendaContactos a = new AgendaContactos(); a.agregar("Ana", "123456"); assertTrue(a.eliminar("aNa")); assertFalse(a.eliminar("Ana")); assertEquals(Optional.empty(), a.telefonoDe("Ana")); }
    @Test public void prefijo() { AgendaContactos a = new AgendaContactos(); a.agregar("carlos", "123456"); a.agregar("Carla", "123457"); a.agregar("Beto", "123458"); assertEquals(Arrays.asList("Carla", "carlos"), a.buscarPorPrefijo("CAR")); assertTrue(a.buscarPorPrefijo("z").isEmpty()); }
}
