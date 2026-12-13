# Tarea T17: clase `ConversorMoneda`

Entrega: un único archivo `ConversorMoneda.java` con `package tareas;` al inicio. Puedes usar cualquier clase de la biblioteca estándar de Java 21.

Implementa la clase pública `ConversorMoneda` en el paquete `tareas`, que convierte montos entre monedas usando tasas expresadas en soles (PEN).

Documentación de los tipos del proyecto que debes usar (ya existen, están compilados en el paquete `proyecto.base` y NO debes reescribirlos; tu clase está en otro paquete, así que debes importarlos):
- `public enum Moneda { PEN, USD, EUR }` — método `String getSimbolo()` que devuelve `"S/"`, `"US$"` y `"EUR"` respectivamente.

API pública requerida:
- `public ConversorMoneda(Map<Moneda, Double> tasasAPen)`: cada valor indica cuántos soles vale una unidad de la moneda. La tasa de `PEN` es siempre 1.0, aunque no esté en el mapa o tenga otro valor. Si el mapa es null, o alguna tasa es null o `<= 0`, lanza `IllegalArgumentException`. El conversor no debe verse afectado por cambios posteriores en el mapa recibido.
- `public double convertir(double monto, Moneda origen, Moneda destino)`: convierte pasando por soles; si no hay tasa para alguna de las monedas lanza `IllegalArgumentException`; si `monto < 0` lanza `IllegalArgumentException`.
- `public String formatear(double monto, Moneda moneda)`: símbolo de la moneda, un espacio y el monto con exactamente dos decimales y punto decimal, por ejemplo `"US$ 12.50"`. Usa `String.format(Locale.US, "%.2f", monto)` para el número.
