package piloto.base;
public sealed interface Evento permits Evento.Entrada, Evento.Salida {
    String sku();
    record Entrada(String sku, int unidades) implements Evento {}
    record Salida(String sku, int unidades) implements Evento {}
}
