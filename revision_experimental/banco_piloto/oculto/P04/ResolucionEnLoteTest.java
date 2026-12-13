package tareas;

import org.junit.Test;
import static org.junit.Assert.*;
import piloto.base.*; import java.util.*; import java.util.concurrent.atomic.AtomicInteger;

public class ResolucionEnLoteTest {
    private final ResolucionEnLote r = new ResolucionEnLote();
    @Test public void normalizaConservaOrdenYEvitaDuplicados() {
        var consultas=new ArrayList<String>(); var mapa=r.resolver(List.of(" b ","a","b"),id->{consultas.add(id);return Optional.of(id);});
        assertEquals(List.of("b","a"),consultas); assertEquals(consultas,new ArrayList<>(mapa.keySet()));
    }
    @Test public void errorNoInterrumpeLasDemas() {
        var mapa=r.resolver(List.of("a","b","c"),id->{if(id.equals("a"))throw new Almacen.Fallo("x"); return id.equals("b")?Optional.empty():Optional.of(3); });
        assertEquals(new Resultado.Error<>("x"),mapa.get("a")); assertEquals(new Resultado.Ausente<>(),mapa.get("b")); assertEquals(new Resultado.Exito<>(3),mapa.get("c"));
    }
    @Test public void validaAntesDeConsultar() {
        var llamadas=new AtomicInteger();
        try { r.resolver(List.of("a"," "),id->{llamadas.incrementAndGet();return Optional.of(2);}); fail(); }
        catch(IllegalArgumentException esperado){ assertEquals(0,llamadas.get()); }
    }
    @Test public void preservaCovarianza() { Almacen<Integer> a=id->Optional.of(5); Map<String,Resultado<Number>> m=r.resolver(List.of("a"),a); assertEquals(new Resultado.Exito<>(5),m.get("a")); }
    @Test(expected=UnsupportedOperationException.class) public void mapaInmutable() { r.resolver(List.of("a"),id->Optional.of(2)).clear(); }
    @Test public void loteVacio() { assertTrue(r.resolver(List.of(),id->{fail();return Optional.empty();}).isEmpty()); }
}
