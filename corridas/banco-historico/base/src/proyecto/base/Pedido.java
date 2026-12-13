package proyecto.base;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
public class Pedido {
    private final String id; private final Cliente cliente;
    private final List<LineaPedido> lineas = new ArrayList<>();
    private EstadoPedido estado = EstadoPedido.PENDIENTE;
    public Pedido(String id, Cliente cliente) { this.id = id; this.cliente = cliente; }
    public String getId() { return id; }
    public Cliente getCliente() { return cliente; }
    public void agregarLinea(Producto producto, int cantidad) { lineas.add(new LineaPedido(producto, cantidad)); }
    public List<LineaPedido> getLineas() { return Collections.unmodifiableList(lineas); }
    public EstadoPedido getEstado() { return estado; }
    public void setEstado(EstadoPedido estado) { this.estado = estado; }
}
