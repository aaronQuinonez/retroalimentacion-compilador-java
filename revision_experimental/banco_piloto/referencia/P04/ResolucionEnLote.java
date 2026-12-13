package tareas;
import piloto.base.Almacen;
import piloto.base.Resultado;
import java.util.*;
public final class ResolucionEnLote {
    public <T> Map<String,Resultado<T>> resolver(List<String> ids, Almacen<? extends T> almacen) {
        if (ids == null || almacen == null) throw new IllegalArgumentException();
        var claves = new LinkedHashSet<String>();
        for (String id : ids) {
            if (id == null || id.isBlank()) throw new IllegalArgumentException();
            claves.add(id.strip());
        }
        var resultado = new LinkedHashMap<String,Resultado<T>>();
        for (String id : claves) {
            try {
                var valor = almacen.buscar(id);
                if (valor.isPresent()) resultado.put(id,new Resultado.Exito<>(valor.get()));
                else resultado.put(id,new Resultado.Ausente<>());
            } catch (Almacen.Fallo error) {
                String m = error.getMessage();
                resultado.put(id,new Resultado.Error<>(m == null || m.isBlank() ? "sin detalle" : m));
            }
        }
        return Collections.unmodifiableMap(resultado);
    }
}
