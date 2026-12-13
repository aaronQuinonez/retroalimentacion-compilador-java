package tareas;
import org.junit.Test;
import static org.junit.Assert.*;
import proyecto.base.*;
import java.util.*;
public class RepositorioProductosMemoriaTest {
    @Test public void esRepositorio() { Repositorio<Producto> r = new RepositorioProductosMemoria(); assertNotNull(r); }
    @Test public void guardarYBuscar() throws Exception { RepositorioProductosMemoria r = new RepositorioProductosMemoria(); r.guardar(new Producto("A1", "x", 1)); assertTrue(r.buscarPorId("A1").isPresent()); assertFalse(r.buscarPorId("Z").isPresent()); }
    @Test(expected = AccesoDatosException.class) public void nulo() throws Exception { new RepositorioProductosMemoria().guardar(null); }
    @Test(expected = AccesoDatosException.class) public void codigoEnBlanco() throws Exception { new RepositorioProductosMemoria().guardar(new Producto(" ", "x", 1)); }
    @Test public void reemplaza() throws Exception { RepositorioProductosMemoria r = new RepositorioProductosMemoria(); r.guardar(new Producto("A1", "x", 1)); r.guardar(new Producto("A1", "y", 2)); assertEquals(1, r.cantidad()); assertEquals("y", r.buscarPorId("A1").get().getNombre()); }
    @Test public void listarOrdenadoYCopia() throws Exception { RepositorioProductosMemoria r = new RepositorioProductosMemoria(); r.guardar(new Producto("B", "b", 1)); r.guardar(new Producto("A", "a", 1)); List<Producto> l = r.listarTodos(); assertEquals("A", l.get(0).getCodigo()); assertEquals("B", l.get(1).getCodigo()); try { l.clear(); } catch (UnsupportedOperationException e) { } assertEquals(2, r.cantidad()); }
    @Test public void eliminar() throws Exception { RepositorioProductosMemoria r = new RepositorioProductosMemoria(); r.guardar(new Producto("A", "a", 1)); assertTrue(r.eliminar("A")); assertFalse(r.eliminar("A")); }
}
