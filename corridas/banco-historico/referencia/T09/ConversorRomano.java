package tareas;
public class ConversorRomano {
    private static final int[] V = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
    private static final String[] S = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
    public static String aRomano(int n) { if (n < 1 || n > 3999) throw new IllegalArgumentException(); StringBuilder sb = new StringBuilder(); for (int i = 0; i < V.length; i++) while (n >= V[i]) { sb.append(S[i]); n -= V[i]; } return sb.toString(); }
    public static int aEntero(String r) { if (r == null || r.isEmpty()) throw new IllegalArgumentException(); String u = r.toUpperCase(); int n = 0, i = 0; for (int k = 0; k < V.length; k++) while (u.startsWith(S[k], i)) { n += V[k]; i += S[k].length(); } if (i != u.length() || n < 1 || n > 3999 || !aRomano(n).equals(u)) throw new IllegalArgumentException(); return n; }
}
