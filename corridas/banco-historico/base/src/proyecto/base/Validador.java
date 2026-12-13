package proyecto.base;
public interface Validador<T> {
    ResultadoValidacion validar(T valor);
}
