package tareas;
import java.util.*;
public class CuentaBancaria {
    private final String titular; private double saldo; private final List<String> mov = new ArrayList<>();
    public CuentaBancaria(String titular) { if (titular == null || titular.isBlank()) throw new IllegalArgumentException(); this.titular = titular; }
    public String getTitular() { return titular; }
    public double getSaldo() { return saldo; }
    public void depositar(double m) { if (m <= 0) throw new IllegalArgumentException(); saldo += m; mov.add("DEPOSITO:" + m); }
    public void retirar(double m) { if (m <= 0) throw new IllegalArgumentException(); if (m > saldo) throw new IllegalStateException(); saldo -= m; mov.add("RETIRO:" + m); }
    public List<String> getMovimientos() { return Collections.unmodifiableList(new ArrayList<>(mov)); }
}
