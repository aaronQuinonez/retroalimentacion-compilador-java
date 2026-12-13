package tareas;
import proyecto.base.*;
import java.util.*;
public class GestorPedidos {
    private final Notificador n; private final Map<String, Pedido> m = new LinkedHashMap<>();
    public GestorPedidos(Notificador n) { if (n == null) throw new IllegalArgumentException(); this.n = n; }
    public Pedido crear(String id, Cliente c) { if (id == null || c == null) throw new IllegalArgumentException(); if (m.containsKey(id)) throw new IllegalStateException(); Pedido p = new Pedido(id, c); m.put(id, p); return p; }
    private static boolean ok(EstadoPedido a, EstadoPedido b) { if (b == EstadoPedido.CANCELADO) return a == EstadoPedido.PENDIENTE || a == EstadoPedido.PAGADO || a == EstadoPedido.ENVIADO; return (a == EstadoPedido.PENDIENTE && b == EstadoPedido.PAGADO) || (a == EstadoPedido.PAGADO && b == EstadoPedido.ENVIADO) || (a == EstadoPedido.ENVIADO && b == EstadoPedido.ENTREGADO); }
    public void cambiarEstado(String id, EstadoPedido e) { Pedido p = m.get(id); if (p == null) throw new NoSuchElementException(); if (!ok(p.getEstado(), e)) throw new IllegalStateException(); p.setEstado(e); n.enviar(p.getCliente().getCorreo(), "Pedido " + id + ": " + e); }
    public List<Pedido> enEstado(EstadoPedido e) { List<Pedido> r = new ArrayList<>(); for (Pedido p : m.values()) if (p.getEstado() == e) r.add(p); return r; }
}
