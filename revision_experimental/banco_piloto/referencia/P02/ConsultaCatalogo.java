package tareas;
import piloto.base.Almacen;
import piloto.base.Resultado;
public final class ConsultaCatalogo {
    public <T> Resultado<T> consultar(String id, Almacen<? extends T> almacen) {
        if (id == null || id.isBlank() || almacen == null) throw new IllegalArgumentException();
        try {
            var dato = almacen.buscar(id.strip());
            if (dato.isPresent()) return new Resultado.Exito<>(dato.get());
            return new Resultado.Ausente<>();
        } catch (Almacen.Fallo error) {
            String mensaje = error.getMessage();
            return new Resultado.Error<>(mensaje == null || mensaje.isBlank() ? "sin detalle" : mensaje);
        }
    }
}
