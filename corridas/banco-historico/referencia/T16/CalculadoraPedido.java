package tareas;
import proyecto.base.*;
public class CalculadoraPedido {
    private void chk(Pedido p) { if (p == null) throw new IllegalArgumentException(); }
    public double subtotal(Pedido p) { chk(p); double s = 0; for (LineaPedido l : p.getLineas()) s += l.subtotal(); return s; }
    public double descuento(Pedido p) { double s = subtotal(p); return s > 500 ? s * 0.05 : 0; }
    public double impuesto(Pedido p) { return (subtotal(p) - descuento(p)) * 0.18; }
    public double total(Pedido p) { double t = subtotal(p) - descuento(p) + impuesto(p); return Math.round(t * 100) / 100.0; }
    public int unidades(Pedido p) { chk(p); int u = 0; for (LineaPedido l : p.getLineas()) u += l.getCantidad(); return u; }
}
