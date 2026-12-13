package tareas;
import org.junit.Test;
import static org.junit.Assert.*;
import proyecto.base.*;
import java.util.*;
public class ServicioCatalogoTest {
    static class Repo implements Repositorio<Producto> {
        final Map<String, Producto> m = new HashMap<>(); boolean falla; int guardados;
        public Optional<Producto> buscarPorId(String id) { return Optional.ofNullable(m.get(id)); }
        public List<Producto> listarTodos() { return new ArrayList<>(m.values()); }
        public void guardar(Producto p) throws AccesoDatosException { guardados++; if (falla) throw new AccesoDatosException("bd caida"); m.put(p.getCodigo(), p); }
    }
    private Repo repo(Producto... ps) { Repo r = new Repo(); for (Producto p : ps) r.m.put(p.getCodigo(), p); return r; }
    @Test(expected = IllegalArgumentException.class) public void repoNulo() { new ServicioCatalogo(null); }
    @Test public void precio() { ServicioCatalogo s = new ServicioCatalogo(repo(new Producto("A", "a", 3))); assertEquals(Optional.of(3.0), s.precioDe("A")); assertEquals(Optional.empty(), s.precioDe("B")); }
    @Test public void masBaratos() { ServicioCatalogo s = new ServicioCatalogo(repo(new Producto("C", "c", 5), new Producto("B", "b", 1), new Producto("A", "a", 1), new Producto("D", "d", 9))); List<Producto> l = s.masBaratos(3); assertEquals("A", l.get(0).getCodigo()); assertEquals("B", l.get(1).getCodigo()); assertEquals("C", l.get(2).getCodigo()); assertEquals(4, s.masBaratos(10).size()); }
    @Test public void registrarEnvuelveExcepcion() { Repo r = repo(); r.falla = true; try { new ServicioCatalogo(r).registrar(new Producto("A", "a", 1)); fail(); } catch (IllegalStateException e) { assertTrue(e.getCause() instanceof AccesoDatosException); } }
    @Test public void precioNegativoNoLlamaRepo() { Repo r = repo(); try { new ServicioCatalogo(r).registrar(new Producto("A", "a", -1)); fail(); } catch (IllegalArgumentException e) { } assertEquals(0, r.guardados); }
    @Test public void promedio() { assertEquals(0.0, new ServicioCatalogo(repo()).precioPromedio(), 1e-9); assertEquals(2.0, new ServicioCatalogo(repo(new Producto("A", "a", 1), new Producto("B", "b", 3))).precioPromedio(), 1e-9); }
}
