package tareas;
import proyecto.base.Moneda;
import java.util.*;
public class ConversorMoneda {
    private final Map<Moneda, Double> t = new EnumMap<>(Moneda.class);
    public ConversorMoneda(Map<Moneda, Double> m) { if (m == null) throw new IllegalArgumentException(); for (Map.Entry<Moneda, Double> e : m.entrySet()) { if (e.getValue() == null || e.getValue() <= 0) throw new IllegalArgumentException(); t.put(e.getKey(), e.getValue()); } t.put(Moneda.PEN, 1.0); }
    public double convertir(double monto, Moneda o, Moneda d) { if (monto < 0 || !t.containsKey(o) || !t.containsKey(d)) throw new IllegalArgumentException(); return monto * t.get(o) / t.get(d); }
    public String formatear(double monto, Moneda m) { return m.getSimbolo() + " " + String.format(Locale.US, "%.2f", monto); }
}
