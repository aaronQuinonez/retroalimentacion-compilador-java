# P02 — ConsultaCatalogo

Entrega un único archivo `ConsultaCatalogo.java` con el paquete `tareas`, Java 21.

Implementa el método público de instancia `<T> Resultado<T> consultar(String id, Almacen<? extends T> almacen)`. La biblioteca precompilada `piloto.base` proporciona `Almacen<U>`, cuya operación `Optional<U> buscar(String id)` declara la excepción comprobada `Almacen.Fallo`. El resultado se expresa mediante tres records anidados en la interfaz sellada `Resultado<V>`: `Resultado.Exito<V>(V valor)`, `Resultado.Ausente<V>()` y `Resultado.Error<V>(String mensaje)`.

Quita el espacio en blanco exterior del identificador con el criterio de String.strip. Rechaza un identificador nulo o vacío y un almacén nulo con IllegalArgumentException, antes de consultar. Consulta una sola vez y conserva el valor retornado si existe. Para un Optional vacío devuelve Ausente. Para Almacen.Fallo conserva su mensaje en Error, usando «sin detalle» si el mensaje es nulo o blanco. Otras excepciones se propagan.
