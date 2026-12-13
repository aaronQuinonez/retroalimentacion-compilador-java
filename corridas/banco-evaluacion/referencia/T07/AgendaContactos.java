package tareas;
import java.util.*;
public class AgendaContactos {
    private final Map<String, String[]> m = new HashMap<>();
    public void agregar(String n, String t) { if (n == null || n.isBlank() || t == null || !t.matches("\\d{6,}")) throw new IllegalArgumentException(); String k = n.toLowerCase(); if (m.containsKey(k)) throw new IllegalStateException(); m.put(k, new String[]{n, t}); }
    public Optional<String> telefonoDe(String n) { String[] v = n == null ? null : m.get(n.toLowerCase()); return v == null ? Optional.empty() : Optional.of(v[1]); }
    public boolean eliminar(String n) { return n != null && m.remove(n.toLowerCase()) != null; }
    public List<String> buscarPorPrefijo(String p) { List<String> r = new ArrayList<>(); for (Map.Entry<String, String[]> e : m.entrySet()) if (e.getKey().startsWith(p.toLowerCase())) r.add(e.getValue()[0]); r.sort(String.CASE_INSENSITIVE_ORDER); return r; }
    public int cantidad() { return m.size(); }
}
