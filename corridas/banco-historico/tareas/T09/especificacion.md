# Tarea T09: clase `ConversorRomano`

Entrega: un único archivo `ConversorRomano.java` con `package tareas;` al inicio. Puedes usar cualquier clase de la biblioteca estándar de Java 21.

Implementa la clase pública `ConversorRomano` en el paquete `tareas`, con métodos estáticos de conversión entre enteros y números romanos en notación sustractiva estándar (I, V, X, L, C, D, M; por ejemplo 4 = IV, 9 = IX, 40 = XL, 1994 = MCMXCIV).

API pública requerida:
- `public static String aRomano(int numero)`: válido para 1..3999; fuera de ese rango lanza `IllegalArgumentException`.
- `public static int aEntero(String romano)`: acepta solo números romanos en forma canónica (la que produciría `aRomano`), sin distinguir mayúsculas de minúsculas. Si `romano` es null, vacío o no canónico (por ejemplo `"IIII"`, `"IC"`, `"VX"`, `"ABC"`), lanza `IllegalArgumentException`.
