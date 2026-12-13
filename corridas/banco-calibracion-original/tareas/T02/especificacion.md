# Tarea T02: clase `PilaAcotada`

Entrega: un único archivo `PilaAcotada.java` con `package tareas;` al inicio. Puedes usar cualquier clase de la biblioteca estándar de Java 21.

Implementa la clase pública genérica `PilaAcotada<T>` en el paquete `tareas`.

Es una pila (LIFO) con capacidad máxima fija.

API pública requerida:
- `public PilaAcotada(int capacidad)`: si `capacidad <= 0` lanza `IllegalArgumentException`.
- `public void apilar(T elemento)`: si la pila está llena lanza `IllegalStateException`.
- `public T desapilar()`: quita y devuelve el elemento superior; si está vacía lanza `java.util.NoSuchElementException`.
- `public T cima()`: devuelve el elemento superior sin quitarlo; si está vacía lanza `java.util.NoSuchElementException`.
- `public int tamanio()`
- `public boolean estaVacia()`
- `public boolean estaLlena()`
