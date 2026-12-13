package tareas;

import org.junit.Test;
import static org.junit.Assert.*;
import piloto.base.Evento; import java.util.*;

public class BalanceKardexTest {
    private final BalanceKardex k = new BalanceKardex();
    @Test public void conservaOrdenYCeros() {
        var map=k.consolidar(List.of(new Evento.Entrada("z",2),new Evento.Entrada("a",4),new Evento.Salida("z",2)));
        assertEquals(List.of("z","a"), new ArrayList<>(map.keySet())); assertEquals(Integer.valueOf(0),map.get("z"));
    }
    @Test public void entradasCovariantes() { assertEquals(Map.of("x",2),k.consolidar(List.of(new Evento.Entrada("x",2)))); }
    @Test(expected=IllegalStateException.class) public void fallaEnPrimerDeficit() { k.consolidar(List.of(new Evento.Salida("x",1),new Evento.Entrada("x",2))); }
    @Test(expected=IllegalArgumentException.class) public void validaCantidad() { k.consolidar(List.of(new Evento.Salida("x",0))); }
    @Test(expected=ArithmeticException.class) public void desbordamiento() { k.consolidar(List.of(new Evento.Entrada("x",Integer.MAX_VALUE),new Evento.Entrada("x",1))); }
    @Test(expected=UnsupportedOperationException.class) public void resultadoInmutable() { k.consolidar(List.of()).put("x",1); }
    @Test(expected=IllegalArgumentException.class) public void eventoNulo() { k.consolidar(Arrays.asList((Evento)null)); }
}
