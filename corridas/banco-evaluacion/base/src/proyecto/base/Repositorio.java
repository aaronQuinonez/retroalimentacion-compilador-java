package proyecto.base;
import java.util.List;
import java.util.Optional;
public interface Repositorio<T> {
    Optional<T> buscarPorId(String id);
    List<T> listarTodos();
    void guardar(T entidad) throws AccesoDatosException;
}
