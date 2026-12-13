package tareas;
import org.junit.Test;
import static org.junit.Assert.*;
import proyecto.base.*;
import java.util.*;
public class InventarioAlmacenTest {
    static Repositorio<Producto> catalogo(Producto... ps) { Map<String, Producto> m = new LinkedHashMap<>(); for (Producto p : ps) m.put(p.getCodigo(), p); return new Repositorio<Producto>() {
        public Optional<Producto> buscarPorId(String id) { return Optional.ofNullable(m.get(id)); }
        public List<Producto> listarTodos() { return new ArrayList<>(m.values()); }
        public void guardar(Producto p) throws AccesoDatosException { throw new AccesoDatosException("solo lectura"); } }; }
    private final Repositorio<Producto> cat = catalogo(new Producto("B", "b", 2), new Producto("A", "a", 10), new Producto("C", "c", 1));
    @Test public void ingresarYRetirar() { InventarioAlmacen i = new InventarioAlmacen(cat); i.ingresar("A", 5); i.ingresar("A", 3); i.retirar("A", 2); assertEquals(6, i.stock("A")); }
    @Test(expected = NoSuchElementException.class) public void productoInexistente() { new InventarioAlmacen(cat).ingresar("Z", 1); }
    @Test public void retiroExcesivo() { InventarioAlmacen i = new InventarioAlmacen(cat); i.ingresar("B", 1); try { i.retirar("B", 2); fail(); } catch (IllegalStateException e) { } assertEquals(1, i.stock("B")); }
    @Test(expected = IllegalArgumentException.class) public void cantidadInvalida() { new InventarioAlmacen(cat).ingresar("A", 0); }
    @Test public void stockBajo() { InventarioAlmacen i = new InventarioAlmacen(cat); i.ingresar("A", 10); i.ingresar("C", 2); assertEquals(Arrays.asList("B", "C"), i.conStockBajo(3)); }
    @Test public void valor() { InventarioAlmacen i = new InventarioAlmacen(cat); i.ingresar("A", 2); i.ingresar("C", 5); assertEquals(25.0, i.valorTotal(), 1e-9); }
}
