package tareas;
import org.junit.Test;
import static org.junit.Assert.*;
import proyecto.base.Moneda;
import java.util.*;
public class ConversorMonedaTest {
    private Map<Moneda, Double> tasas() { Map<Moneda, Double> m = new HashMap<>(); m.put(Moneda.USD, 3.8); m.put(Moneda.EUR, 4.0); return m; }
    @Test public void usdAPen() { assertEquals(38.0, new ConversorMoneda(tasas()).convertir(10, Moneda.USD, Moneda.PEN), 1e-9); }
    @Test public void eurAUsd() { assertEquals(4.0 * 19 / 3.8, new ConversorMoneda(tasas()).convertir(19, Moneda.EUR, Moneda.USD), 1e-9); }
    @Test public void penSiempreUno() { Map<Moneda, Double> m = tasas(); m.put(Moneda.PEN, 7.0); assertEquals(5.0, new ConversorMoneda(m).convertir(5, Moneda.PEN, Moneda.PEN), 1e-9); }
    @Test(expected = IllegalArgumentException.class) public void tasaFaltante() { Map<Moneda, Double> m = new HashMap<>(); m.put(Moneda.USD, 3.8); new ConversorMoneda(m).convertir(1, Moneda.EUR, Moneda.PEN); }
    @Test(expected = IllegalArgumentException.class) public void tasaInvalida() { Map<Moneda, Double> m = tasas(); m.put(Moneda.EUR, 0.0); new ConversorMoneda(m); }
    @Test public void copiaDefensiva() { Map<Moneda, Double> m = tasas(); ConversorMoneda c = new ConversorMoneda(m); m.put(Moneda.USD, 100.0); assertEquals(3.8, c.convertir(1, Moneda.USD, Moneda.PEN), 1e-9); }
    @Test public void formato() { ConversorMoneda c = new ConversorMoneda(tasas()); assertEquals("US$ 12.50", c.formatear(12.5, Moneda.USD)); assertEquals("S/ 3.00", c.formatear(3, Moneda.PEN)); }
}
