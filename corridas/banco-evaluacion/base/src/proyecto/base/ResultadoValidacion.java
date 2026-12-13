package proyecto.base;
import java.util.List;
public final class ResultadoValidacion {
    private final List<String> errores;
    public ResultadoValidacion(List<String> errores) { this.errores = List.copyOf(errores); }
    public boolean esValido() { return errores.isEmpty(); }
    public List<String> getErrores() { return errores; }
}
