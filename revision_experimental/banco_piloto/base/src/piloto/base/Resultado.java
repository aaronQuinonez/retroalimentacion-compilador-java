package piloto.base;
public sealed interface Resultado<T> permits Resultado.Exito, Resultado.Ausente, Resultado.Error {
    record Exito<T>(T valor) implements Resultado<T> {}
    record Ausente<T>() implements Resultado<T> {}
    record Error<T>(String mensaje) implements Resultado<T> {}
}
