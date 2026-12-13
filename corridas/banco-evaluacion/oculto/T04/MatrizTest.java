package tareas;
import org.junit.Test;
import static org.junit.Assert.*;
public class MatrizTest {
    private Matriz m(int f, int c, double... v) { Matriz r = new Matriz(f, c); int k = 0; for (int i = 0; i < f; i++) for (int j = 0; j < c; j++) r.set(i, j, v[k++]); return r; }
    @Test(expected = IllegalArgumentException.class) public void dimensionInvalida() { new Matriz(0, 2); }
    @Test(expected = IndexOutOfBoundsException.class) public void fueraDeRango() { new Matriz(2, 2).get(2, 0); }
    @Test public void suma() { Matriz r = m(1, 2, 1, 2).sumar(m(1, 2, 3, 4)); assertEquals(4.0, r.get(0, 0), 1e-9); assertEquals(6.0, r.get(0, 1), 1e-9); }
    @Test(expected = IllegalArgumentException.class) public void sumaIncompatible() { new Matriz(1, 2).sumar(new Matriz(2, 1)); }
    @Test public void producto() { Matriz r = m(2, 2, 1, 2, 3, 4).multiplicar(m(2, 1, 5, 6)); assertEquals(2, r.getFilas()); assertEquals(1, r.getColumnas()); assertEquals(17.0, r.get(0, 0), 1e-9); assertEquals(39.0, r.get(1, 0), 1e-9); }
    @Test(expected = IllegalArgumentException.class) public void productoIncompatible() { new Matriz(2, 3).multiplicar(new Matriz(2, 3)); }
    @Test public void transpuestaYNoMutacion() { Matriz a = m(2, 3, 1, 2, 3, 4, 5, 6); Matriz t = a.transpuesta(); assertEquals(3, t.getFilas()); assertEquals(6.0, t.get(2, 1), 1e-9); assertEquals(2, a.getFilas()); assertEquals(2.0, a.get(0, 1), 1e-9); }
}
