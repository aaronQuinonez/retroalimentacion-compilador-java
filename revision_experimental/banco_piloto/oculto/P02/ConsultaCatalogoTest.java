package tareas;

import org.junit.Test;
import static org.junit.Assert.*;
import piloto.base.*; import java.util.Optional; import java.util.concurrent.atomic.AtomicInteger;

public class ConsultaCatalogoTest {
    private final ConsultaCatalogo c = new ConsultaCatalogo();
    @Test public void conservaTipoCovariante() {
        Almacen<Integer> almacen=id->Optional.of(4); Resultado<Number> r=c.consultar("x",almacen);
        assertEquals(new Resultado.Exito<>(4),r);
    }
    @Test public void recortaYConsultaSoloUnaVez() {
        var llamadas=new AtomicInteger();
        assertEquals(new Resultado.Exito<>("a"),c.consultar("  a  ",id->{ llamadas.incrementAndGet(); return Optional.of(id); }));
        assertEquals(1,llamadas.get());
    }
    @Test public void resultadoAusente() { assertEquals(new Resultado.Ausente<>(), c.consultar("x",id->Optional.empty())); }
    @Test public void conservaDetalle() { assertEquals(new Resultado.Error<>("caído"),c.consultar("x",id->{throw new Almacen.Fallo("caído");})); }
    @Test public void detalleNulo() { assertEquals(new Resultado.Error<>("sin detalle"),c.consultar("x",id->{throw new Almacen.Fallo(null);})); }
    @Test(expected=IllegalArgumentException.class) public void rechazaIdBlanco() { c.consultar(" ",id->{fail();return Optional.empty();}); }
    @Test(expected=IllegalStateException.class) public void propagaOtrosFallos() { c.consultar("x",id->{throw new IllegalStateException();}); }
}
