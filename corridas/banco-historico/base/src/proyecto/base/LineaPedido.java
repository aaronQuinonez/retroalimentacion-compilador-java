package proyecto.base;
public final class LineaPedido {
    private final Producto producto; private final int cantidad;
    public LineaPedido(Producto producto, int cantidad) { this.producto = producto; this.cantidad = cantidad; }
    public Producto getProducto() { return producto; }
    public int getCantidad() { return cantidad; }
    public double subtotal() { return producto.getPrecio() * cantidad; }
}
