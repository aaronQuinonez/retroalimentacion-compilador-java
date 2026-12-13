package tareas;
import java.util.*;
public class ColaPrioridadTareas {
    private record E(String n, int p, long s) {}
    private long seq; private final PriorityQueue<E> q = new PriorityQueue<>((a, b) -> a.p != b.p ? Integer.compare(b.p, a.p) : Long.compare(a.s, b.s));
    public void agregar(String n, int p) { if (n == null || n.isBlank()) throw new IllegalArgumentException(); q.add(new E(n, p, seq++)); }
    public String siguiente() { if (q.isEmpty()) throw new NoSuchElementException(); return q.poll().n; }
    public String verSiguiente() { if (q.isEmpty()) throw new NoSuchElementException(); return q.peek().n; }
    public boolean estaVacia() { return q.isEmpty(); }
    public int tamanio() { return q.size(); }
    public List<String> pendientesEnOrden() { PriorityQueue<E> c = new PriorityQueue<>(q); List<String> r = new ArrayList<>(); while (!c.isEmpty()) r.add(c.poll().n); return r; }
}
