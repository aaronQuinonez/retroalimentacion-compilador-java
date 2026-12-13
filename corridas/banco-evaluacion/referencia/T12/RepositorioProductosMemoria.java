package tareas;
import proyecto.base.*;
import java.util.*;
public class RepositorioProductosMemoria implements Repositorio<Producto> {
    private final TreeMap<String, Producto> m = new TreeMap<>();
    public Optional<Producto> buscarPorId(String id) { return Optional.ofNullable(id == null ? null : m.get(id)); }
    public List<Producto> listarTodos() { return new ArrayList<>(m.values()); }
    public void guardar(Producto p) throws AccesoDatosException { if (p == null || p.getCodigo() == null || p.getCodigo().isBlank()) throw new AccesoDatosException("invalido"); m.put(p.getCodigo(), p); }
    public boolean eliminar(String c) { return m.remove(c) != null; }
    public int cantidad() { return m.size(); }
}
