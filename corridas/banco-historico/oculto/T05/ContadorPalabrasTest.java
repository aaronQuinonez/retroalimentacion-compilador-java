package tareas;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.*;
public class ContadorPalabrasTest {
    @Test(expected = IllegalArgumentException.class) public void nulo() { new ContadorPalabras(null); }
    @Test public void conteoBasico() { ContadorPalabras c = new ContadorPalabras("Hola, hola mundo!"); assertEquals(3, c.total()); assertEquals(2, c.distintas()); assertEquals(2, c.frecuencia("HOLA")); }
    @Test public void digitosSeparan() { ContadorPalabras c = new ContadorPalabras("abc123def"); assertEquals(2, c.total()); }
    @Test public void acentos() { ContadorPalabras c = new ContadorPalabras("Año año canción"); assertEquals(2, c.frecuencia("año")); assertEquals(1, c.frecuencia("CANCIÓN")); }
    @Test public void masFrecuentesOrden() { ContadorPalabras c = new ContadorPalabras("b a c b a d b"); assertEquals(Arrays.asList("b", "a", "c"), c.masFrecuentes(3)); }
    @Test public void masFrecuentesPocas() { assertEquals(Arrays.asList("x"), new ContadorPalabras("x").masFrecuentes(5)); }
    @Test public void vacio() { ContadorPalabras c = new ContadorPalabras(" ... "); assertEquals(0, c.total()); assertTrue(c.masFrecuentes(2).isEmpty()); }
}
