package tareas;
import piloto.base.Oferta;
import java.math.BigDecimal;
import java.util.*;
public final class SeleccionOfertas {
    public Optional<Oferta> elegir(Collection<Oferta> ofertas, BigDecimal presupuesto) {
        if (ofertas == null || presupuesto == null || presupuesto.signum() < 0) throw new IllegalArgumentException();
        var orden = Comparator.comparing(Oferta::precio).thenComparingInt(Oferta::plazo).thenComparing(Oferta::proveedor);
        Oferta mejor = null;
        for (Oferta oferta : ofertas) {
            if (oferta == null || oferta.proveedor() == null || oferta.proveedor().isBlank()
                    || oferta.precio() == null || oferta.precio().signum() < 0 || oferta.plazo() < 0) {
                throw new IllegalArgumentException();
            }
            if (oferta.precio().compareTo(presupuesto) <= 0 && (mejor == null || orden.compare(oferta, mejor) < 0)) {
                mejor = oferta;
            }
        }
        return Optional.ofNullable(mejor);
    }
}
