package proyecto.base;
public enum Moneda {
    PEN("S/"), USD("US$"), EUR("EUR");
    private final String simbolo;
    Moneda(String simbolo) { this.simbolo = simbolo; }
    public String getSimbolo() { return simbolo; }
}
