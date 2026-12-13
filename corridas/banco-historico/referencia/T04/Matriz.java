package tareas;
public class Matriz {
    private final double[][] a; private final int f, c;
    public Matriz(int f, int c) { if (f <= 0 || c <= 0) throw new IllegalArgumentException(); this.f = f; this.c = c; a = new double[f][c]; }
    public int getFilas() { return f; }
    public int getColumnas() { return c; }
    private void chk(int i, int j) { if (i < 0 || i >= f || j < 0 || j >= c) throw new IndexOutOfBoundsException(); }
    public double get(int i, int j) { chk(i, j); return a[i][j]; }
    public void set(int i, int j, double v) { chk(i, j); a[i][j] = v; }
    public Matriz sumar(Matriz o) { if (o.f != f || o.c != c) throw new IllegalArgumentException(); Matriz r = new Matriz(f, c); for (int i = 0; i < f; i++) for (int j = 0; j < c; j++) r.a[i][j] = a[i][j] + o.a[i][j]; return r; }
    public Matriz multiplicar(Matriz o) { if (c != o.f) throw new IllegalArgumentException(); Matriz r = new Matriz(f, o.c); for (int i = 0; i < f; i++) for (int j = 0; j < o.c; j++) { double s = 0; for (int k = 0; k < c; k++) s += a[i][k] * o.a[k][j]; r.a[i][j] = s; } return r; }
    public Matriz transpuesta() { Matriz r = new Matriz(c, f); for (int i = 0; i < f; i++) for (int j = 0; j < c; j++) r.a[j][i] = a[i][j]; return r; }
}
