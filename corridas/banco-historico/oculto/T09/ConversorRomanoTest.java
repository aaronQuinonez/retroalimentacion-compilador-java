package tareas;
import org.junit.Test;
import static org.junit.Assert.*;
public class ConversorRomanoTest {
    @Test public void aRomano() { assertEquals("IV", ConversorRomano.aRomano(4)); assertEquals("MCMXCIV", ConversorRomano.aRomano(1994)); assertEquals("MMMCMXCIX", ConversorRomano.aRomano(3999)); }
    @Test(expected = IllegalArgumentException.class) public void ceroInvalido() { ConversorRomano.aRomano(0); }
    @Test(expected = IllegalArgumentException.class) public void mayorInvalido() { ConversorRomano.aRomano(4000); }
    @Test public void aEntero() { assertEquals(1994, ConversorRomano.aEntero("MCMXCIV")); assertEquals(9, ConversorRomano.aEntero("ix")); }
    @Test public void idaYVuelta() { for (int i = 1; i <= 3999; i++) assertEquals(i, ConversorRomano.aEntero(ConversorRomano.aRomano(i))); }
    @Test(expected = IllegalArgumentException.class) public void noCanonico() { ConversorRomano.aEntero("IIII"); }
    @Test(expected = IllegalArgumentException.class) public void restaInvalida() { ConversorRomano.aEntero("IC"); }
    @Test(expected = IllegalArgumentException.class) public void caracteresInvalidos() { ConversorRomano.aEntero("ABC"); }
}
