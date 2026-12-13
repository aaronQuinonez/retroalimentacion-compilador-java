package proyecto.base;
import java.util.Objects;
public final class Producto {
    private final String codigo; private final String nombre; private final double precio;
    public Producto(String codigo, String nombre, double precio) { this.codigo = codigo; this.nombre = nombre; this.precio = precio; }
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    @Override public boolean equals(Object o) { return o instanceof Producto p && p.codigo.equals(codigo); }
    @Override public int hashCode() { return Objects.hash(codigo); }
}
