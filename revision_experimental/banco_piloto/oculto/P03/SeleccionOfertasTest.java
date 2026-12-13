package tareas;

import org.junit.Test;
import static org.junit.Assert.*;
import piloto.base.Oferta; import java.util.*; import java.math.BigDecimal;

public class SeleccionOfertasTest {
    private final SeleccionOfertas seleccion=new SeleccionOfertas();
    private Oferta o(String proveedor,String precio,int plazo) { return new Oferta(proveedor,new BigDecimal(precio),plazo); }
    @Test public void incluyeLimiteConEscalaDistinta() { assertEquals(Optional.of(o("x","2.00",3)),seleccion.elegir(List.of(o("x","2.00",3)),new BigDecimal("2"))); }
    @Test public void desempataPorPlazoYNombre() { assertEquals(o("a","1",2),seleccion.elegir(List.of(o("b","1",2),o("a","1",3),o("a","1",2)),BigDecimal.TEN).orElseThrow()); }
    @Test public void conservaIdentidadEnEmpate() { var a=o("a","1.0",1); var b=o("a","1.00",1); assertSame(a,seleccion.elegir(List.of(a,b),BigDecimal.TEN).orElseThrow()); }
    @Test public void respetaPrecioAntesQuePlazo() { assertEquals(o("z","1",20),seleccion.elegir(List.of(o("a","2",1),o("z","1",20)),BigDecimal.TEN).orElseThrow()); }
    @Test public void vacioSiExcede() { assertEquals(Optional.empty(),seleccion.elegir(List.of(o("a","11",1)),BigDecimal.TEN)); }
    @Test(expected=IllegalArgumentException.class) public void validaInviables() { seleccion.elegir(List.of(o("x","1",3),o(" ","11",4)),BigDecimal.TEN); }
}
