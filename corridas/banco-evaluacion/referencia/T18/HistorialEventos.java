package tareas;
import proyecto.base.Reloj;
import java.util.*;
public class HistorialEventos {
    private final Reloj r; private final int cap; private final Deque<String[]> d = new ArrayDeque<>();
    public HistorialEventos(Reloj r, int cap) { if (r == null || cap <= 0) throw new IllegalArgumentException(); this.r = r; this.cap = cap; }
    public void registrar(String s) { if (s == null || s.isBlank()) throw new IllegalArgumentException(); d.addLast(new String[]{String.valueOf(r.ahoraEnMillis()), s}); if (d.size() > cap) d.removeFirst(); }
    public List<String> ultimos(int n) { if (n < 0) throw new IllegalArgumentException(); List<String> l = new ArrayList<>(); Iterator<String[]> it = d.descendingIterator(); while (it.hasNext() && l.size() < n) { String[] e = it.next(); l.add(e[0] + ":" + e[1]); } return l; }
    public int contarDesde(long t) { int c = 0; for (String[] e : d) if (Long.parseLong(e[0]) >= t) c++; return c; }
    public int tamanio() { return d.size(); }
}
