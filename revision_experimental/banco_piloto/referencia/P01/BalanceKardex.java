package tareas;
import piloto.base.Evento;
import java.util.*;
public final class BalanceKardex {
    public Map<String,Integer> consolidar(List<? extends Evento> eventos) {
        if (eventos == null) throw new IllegalArgumentException();
        var saldo = new LinkedHashMap<String,Integer>();
        for (Evento evento : eventos) {
            if (evento == null || evento.sku() == null || evento.sku().isBlank()) throw new IllegalArgumentException();
            int anterior = saldo.getOrDefault(evento.sku(), 0);
            int nuevo = switch (evento) {
                case Evento.Entrada e -> Math.addExact(anterior, positivo(e.unidades()));
                case Evento.Salida s -> anterior - positivo(s.unidades());
            };
            if (nuevo < 0) throw new IllegalStateException();
            saldo.put(evento.sku(), nuevo);
        }
        return Collections.unmodifiableMap(saldo);
    }
    private static int positivo(int unidades) {
        if (unidades <= 0) throw new IllegalArgumentException();
        return unidades;
    }
}
