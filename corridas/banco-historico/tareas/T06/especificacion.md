# Tarea T06: clase `Fraccion`

Entrega: un único archivo `Fraccion.java` con `package tareas;` al inicio. Puedes usar cualquier clase de la biblioteca estándar de Java 21.

Implementa la clase pública e inmutable `Fraccion` en el paquete `tareas`, que representa un número racional. Debe implementar `Comparable<Fraccion>`.

Toda fracción se almacena normalizada: numerador y denominador reducidos por su máximo común divisor y denominador siempre positivo (el signo va en el numerador). El cero se representa como 0/1.

API pública requerida:
- `public Fraccion(long numerador, long denominador)`: si el denominador es 0 lanza `ArithmeticException`.
- `public long getNumerador()`, `public long getDenominador()`
- `public Fraccion sumar(Fraccion o)`, `public Fraccion restar(Fraccion o)`, `public Fraccion multiplicar(Fraccion o)`
- `public Fraccion dividir(Fraccion o)`: si `o` vale cero lanza `ArithmeticException`.
- `public double valor()`
- `equals` y `hashCode` coherentes con el valor (por ejemplo, 1/2 es igual a 2/4).
- `toString()`: `"n/d"`, por ejemplo `"-3/4"`; si el denominador es 1, solo el numerador, por ejemplo `"5"`.
- `compareTo` según el valor numérico.
