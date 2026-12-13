package tareas;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.*;
public class ValidadorContrasenaTest {
    @Test public void valida() { assertTrue(ValidadorContrasena.esValida("Segura123")); assertTrue(ValidadorContrasena.problemas("Segura123").isEmpty()); }
    @Test public void nula() { assertEquals(Arrays.asList("NULA"), ValidadorContrasena.problemas(null)); assertFalse(ValidadorContrasena.esValida(null)); }
    @Test public void todosLosProblemasEnOrden() { assertEquals(Arrays.asList("LONGITUD", "MAYUSCULA", "DIGITO", "ESPACIO"), ValidadorContrasena.problemas("a b")); }
    @Test public void soloMinuscula() { assertEquals(Arrays.asList("MINUSCULA"), ValidadorContrasena.problemas("ABCDEFG1")); }
    @Test public void espacio() { assertEquals(Arrays.asList("ESPACIO"), ValidadorContrasena.problemas("Abc 12345")); }
    @Test public void vacia() { assertEquals(Arrays.asList("LONGITUD", "MAYUSCULA", "MINUSCULA", "DIGITO"), ValidadorContrasena.problemas("")); }
}
