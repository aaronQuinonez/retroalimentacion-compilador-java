package piloto.base;
import java.util.Optional;
public interface Almacen<T> {
    Optional<T> buscar(String id) throws Almacen.Fallo;
    final class Fallo extends Exception {
        public Fallo(String detalle) { super(detalle); }
    }
}
