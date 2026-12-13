package tareas;
import java.util.*;
public class ValidadorContrasena {
    public static List<String> problemas(String c) { List<String> r = new ArrayList<>(); if (c == null) { r.add("NULA"); return r; } if (c.length() < 8) r.add("LONGITUD"); if (c.chars().noneMatch(Character::isUpperCase)) r.add("MAYUSCULA"); if (c.chars().noneMatch(Character::isLowerCase)) r.add("MINUSCULA"); if (c.chars().noneMatch(Character::isDigit)) r.add("DIGITO"); if (c.chars().anyMatch(Character::isWhitespace)) r.add("ESPACIO"); return r; }
    public static boolean esValida(String c) { return problemas(c).isEmpty(); }
}
