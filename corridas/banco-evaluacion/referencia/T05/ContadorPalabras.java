package tareas;
import java.util.*;
public class ContadorPalabras {
    private final Map<String, Integer> f = new HashMap<>(); private int total;
    public ContadorPalabras(String t) { if (t == null) throw new IllegalArgumentException(); StringBuilder sb = new StringBuilder(); for (char ch : (t + " ").toCharArray()) { if (Character.isLetter(ch)) sb.append(Character.toLowerCase(ch)); else if (sb.length() > 0) { f.merge(sb.toString(), 1, Integer::sum); total++; sb.setLength(0); } } }
    public int total() { return total; }
    public int distintas() { return f.size(); }
    public int frecuencia(String p) { return p == null ? 0 : f.getOrDefault(p.toLowerCase(), 0); }
    public List<String> masFrecuentes(int n) { if (n < 0) throw new IllegalArgumentException(); List<String> l = new ArrayList<>(f.keySet()); l.sort((a, b) -> f.get(b) - f.get(a) != 0 ? f.get(b) - f.get(a) : a.compareTo(b)); return new ArrayList<>(l.subList(0, Math.min(n, l.size()))); }
}
