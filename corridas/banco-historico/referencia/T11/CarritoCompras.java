package tareas;
import proyecto.base.Producto;
import java.util.*;
public class CarritoCompras {
    private final Map<String, Producto> p = new LinkedHashMap<>(); private final Map<String, Integer> c = new HashMap<>(); private double desc;
    public void agregar(Producto pr, int n) { if (pr == null || n <= 0) throw new IllegalArgumentException(); p.put(pr.getCodigo(), pr); c.merge(pr.getCodigo(), n, Integer::sum); }
    public boolean quitar(String cod) { c.remove(cod); return p.remove(cod) != null; }
    public int cantidadDe(String cod) { return c.getOrDefault(cod, 0); }
    public double subtotal() { double s = 0; for (String k : p.keySet()) s += p.get(k).getPrecio() * c.get(k); return s; }
    public void aplicarDescuento(double d) { if (d < 0 || d > 100) throw new IllegalArgumentException(); desc = d; }
    public double total() { return subtotal() * (1 - desc / 100); }
    public int cantidadProductosDistintos() { return p.size(); }
}
