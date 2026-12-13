package tareas;
import proyecto.base.*;
import java.util.*;
public class ServicioRecordatorios {
    private record R(String d, String m, long t, long s) {}
    private final Notificador n; private final Reloj r; private final List<R> l = new ArrayList<>(); private long seq;
    public ServicioRecordatorios(Notificador n, Reloj r) { if (n == null || r == null) throw new IllegalArgumentException(); this.n = n; this.r = r; }
    public void programar(String d, String m, long t) { if (d == null || d.isBlank() || m == null || m.isBlank()) throw new IllegalArgumentException(); l.add(new R(d, m, t, seq++)); }
    public int procesarPendientes() { long a = r.ahoraEnMillis(); List<R> v = new ArrayList<>(); for (R x : l) if (x.t <= a) v.add(x); v.sort(Comparator.comparingLong(R::t).thenComparingLong(R::s)); for (R x : v) n.enviar(x.d, x.m); l.removeAll(v); return v.size(); }
    public int pendientes() { return l.size(); }
}
