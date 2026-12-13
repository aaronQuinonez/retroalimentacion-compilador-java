package tareas;
import proyecto.base.*;
import java.util.*;
public class ValidadorCliente implements Validador<Cliente> {
    public ResultadoValidacion validar(Cliente c) { List<String> e = new ArrayList<>(); if (c == null) { e.add("cliente nulo"); return new ResultadoValidacion(e); }
        if (c.getId() == null || c.getId().isBlank()) e.add("id requerido");
        if (c.getNombre() == null || c.getNombre().trim().length() < 2) e.add("nombre muy corto");
        String co = c.getCorreo(); boolean ok = false; if (co != null && co.indexOf('@') >= 0 && co.indexOf('@') == co.lastIndexOf('@')) { String d = co.substring(co.indexOf('@') + 1); int p = d.indexOf('.', 1); while (p > 0) { if (p < d.length() - 1) { ok = true; break; } p = d.indexOf('.', p + 1); } } if (!ok) e.add("correo invalido");
        return new ResultadoValidacion(e); }
}
