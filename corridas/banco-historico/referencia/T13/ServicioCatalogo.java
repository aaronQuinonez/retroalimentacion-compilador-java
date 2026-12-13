package tareas;
import proyecto.base.*;
import java.util.*;
public class ServicioCatalogo {
    private final Repositorio<Producto> r;
    public ServicioCatalogo(Repositorio<Producto> r) { if (r == null) throw new IllegalArgumentException(); this.r = r; }
    public Optional<Double> precioDe(String c) { return r.buscarPorId(c).map(Producto::getPrecio); }
    public List<Producto> masBaratos(int n) { if (n < 0) throw new IllegalArgumentException(); List<Producto> l = new ArrayList<>(r.listarTodos()); l.sort(Comparator.comparingDouble(Producto::getPrecio).thenComparing(Producto::getCodigo)); return new ArrayList<>(l.subList(0, Math.min(n, l.size()))); }
    public void registrar(Producto p) { if (p.getPrecio() < 0) throw new IllegalArgumentException(); try { r.guardar(p); } catch (AccesoDatosException e) { throw new IllegalStateException(e); } }
    public double precioPromedio() { return r.listarTodos().stream().mapToDouble(Producto::getPrecio).average().orElse(0.0); }
}
