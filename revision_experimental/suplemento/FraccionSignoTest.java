package tareas;

import org.junit.Test;
import static org.junit.Assert.assertEquals;

public class FraccionSignoTest {
    @Test
    public void normalizaDenominadorNegativoEnFraccionIrreducible() {
        Fraccion fraccion = new Fraccion(1, -2);
        assertEquals(-1, fraccion.getNumerador());
        assertEquals(2, fraccion.getDenominador());
        assertEquals(new Fraccion(-1, 2), fraccion);
    }
}
