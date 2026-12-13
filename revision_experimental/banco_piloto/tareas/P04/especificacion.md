# P04 — ResolucionEnLote

Entrega un único archivo `ResolucionEnLote.java` con el paquete `tareas`, Java 21.

Implementa el método de instancia público `<T> Map<String, Resultado<T>> resolver(List<String> ids, Almacen<? extends T> almacen)`. El SDK `piloto.base` define `Almacen<U>` con `Optional<U> buscar(String id) throws Almacen.Fallo` (excepción comprobada), y la interfaz `Resultado<V>` con los records anidados `Resultado.Exito<V>(V valor)`, `Resultado.Ausente<V>()` y `Resultado.Error<V>(String mensaje)`.

Rechaza con IllegalArgumentException una lista o almacén nulos y cualquier identificador nulo o blanco; valida toda la lista antes de consultar el almacén. Normaliza los identificadores con String.strip y consulta una vez por identificador normalizado. Devuelve un mapa inmutable en orden de primera aparición. Un Optional vacío se marca Ausente y una excepción Almacen.Fallo se marca Error con su mensaje («sin detalle» si es nulo o blanco), continuando el lote. Otras excepciones se propagan.
