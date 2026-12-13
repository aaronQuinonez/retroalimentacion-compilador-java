package tareas;
import java.util.Objects;
public final class Fraccion implements Comparable<Fraccion> {
    private final long n, d;
    public Fraccion(long n, long d) { if (d == 0) throw new ArithmeticException(); if (d < 0) { n = -n; d = -d; } long g = gcd(Math.abs(n), d); if (g == 0) g = 1; this.n = n / g; this.d = n == 0 ? 1 : d / g; }
    private static long gcd(long a, long b) { while (b != 0) { long t = a % b; a = b; b = t; } return a; }
    public long getNumerador() { return n; }
    public long getDenominador() { return d; }
    public Fraccion sumar(Fraccion o) { return new Fraccion(n * o.d + o.n * d, d * o.d); }
    public Fraccion restar(Fraccion o) { return new Fraccion(n * o.d - o.n * d, d * o.d); }
    public Fraccion multiplicar(Fraccion o) { return new Fraccion(n * o.n, d * o.d); }
    public Fraccion dividir(Fraccion o) { if (o.n == 0) throw new ArithmeticException(); return new Fraccion(n * o.d, d * o.n); }
    public double valor() { return (double) n / d; }
    @Override public boolean equals(Object x) { return x instanceof Fraccion f && f.n == n && f.d == d; }
    @Override public int hashCode() { return Objects.hash(n, d); }
    @Override public String toString() { return d == 1 ? String.valueOf(n) : n + "/" + d; }
    @Override public int compareTo(Fraccion o) { return Long.compare(n * o.d, o.n * d); }
}
