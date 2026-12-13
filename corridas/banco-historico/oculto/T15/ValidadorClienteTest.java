package tareas;
import org.junit.Test;
import static org.junit.Assert.*;
import proyecto.base.*;
import java.util.*;
public class ValidadorClienteTest {
    private final Validador<Cliente> v = new ValidadorCliente();
    @Test public void valido() { assertTrue(v.validar(new Cliente("1", "Ana", "ana@unsa.edu.pe")).esValido()); }
    @Test public void nulo() { assertEquals(Arrays.asList("cliente nulo"), v.validar(null).getErrores()); }
    @Test public void todosLosErrores() { assertEquals(Arrays.asList("id requerido", "nombre muy corto", "correo invalido"), v.validar(new Cliente(" ", " A ", "sin-arroba")).getErrores()); }
    @Test public void dosArrobas() { assertEquals(Arrays.asList("correo invalido"), v.validar(new Cliente("1", "Ana", "a@b@c.pe")).getErrores()); }
    @Test public void puntoAlFinalOInicio() { assertFalse(v.validar(new Cliente("1", "Ana", "a@dominio.")).esValido()); assertFalse(v.validar(new Cliente("1", "Ana", "a@.pe")).esValido()); }
    @Test public void nombreNulo() { assertEquals(Arrays.asList("nombre muy corto"), v.validar(new Cliente("1", null, "a@b.pe")).getErrores()); }
}
