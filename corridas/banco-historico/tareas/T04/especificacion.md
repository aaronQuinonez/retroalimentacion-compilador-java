# Tarea T04: clase `Matriz`

Entrega: un único archivo `Matriz.java` con `package tareas;` al inicio. Puedes usar cualquier clase de la biblioteca estándar de Java 21.

Implementa la clase pública `Matriz` en el paquete `tareas`, que representa una matriz de números `double` de dimensiones fijas. Las operaciones no modifican los operandos: devuelven una matriz nueva.

API pública requerida:
- `public Matriz(int filas, int columnas)`: crea una matriz de ceros; si alguna dimensión es `<= 0` lanza `IllegalArgumentException`.
- `public int getFilas()`, `public int getColumnas()`
- `public double get(int fila, int columna)` y `public void set(int fila, int columna, double valor)`: índices desde 0; si están fuera de rango lanzan `IndexOutOfBoundsException`.
- `public Matriz sumar(Matriz otra)`: si las dimensiones no coinciden lanza `IllegalArgumentException`.
- `public Matriz multiplicar(Matriz otra)`: producto matricial; si `this.getColumnas() != otra.getFilas()` lanza `IllegalArgumentException`.
- `public Matriz transpuesta()`
