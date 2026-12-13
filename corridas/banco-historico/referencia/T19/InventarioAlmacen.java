package tareas;
import proyecto.base.*;
import java.util.*;
public class InventarioAlmacen {
    private final Repositorio<Producto> c; private final Map<String, Integer> s = new HashMap<>();
    public InventarioAlmacen(Repositorio<Producto> c) { if (c == null) throw new IllegalArgumentException(); this.c = c; }
    public void ingresar(String cod, int n) { if (n <= 0) throw new IllegalArgumentException(); if (c.buscarPorId(cod).isEmpty()) throw new NoSuchElementException(); s.merge(cod, n, Integer::sum); }
    public void retirar(String cod, int n) { if (n <= 0) throw new IllegalArgumentException(); if (stock(cod) < n) throw new IllegalStateException(); s.put(cod, stock(cod) - n); }
    public int stock(String cod) { return s.getOrDefault(cod, 0); }
    public List<String> conStockBajo(int u) { List<String> r = new ArrayList<>(); for (Producto p : c.listarTodos()) if (stock(p.getCodigo()) < u) r.add(p.getCodigo()); Collections.sort(r); return r; }
    public double valorTotal() { double v = 0; for (Map.Entry<String, Integer> e : s.entrySet()) v += e.getValue() * c.buscarPorId(e.getKey()).map(Producto::getPrecio).orElse(0.0); return v; }
}
