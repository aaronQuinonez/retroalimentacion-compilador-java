# Tarea T03: clase `CacheLRU`

Entrega: un único archivo `CacheLRU.java` con `package tareas;` al inicio. Puedes usar cualquier clase de la biblioteca estándar de Java 21.

Implementa la clase pública genérica `CacheLRU<K, V>` en el paquete `tareas`.

Es una caché con capacidad máxima que, al superar la capacidad, expulsa la entrada usada hace más tiempo (Least Recently Used). Tanto `obtener` (cuando la clave existe) como `poner` cuentan como uso de la clave.

API pública requerida:
- `public CacheLRU(int capacidad)`: si `capacidad <= 0` lanza `IllegalArgumentException`.
- `public V obtener(K clave)`: devuelve el valor o `null` si la clave no está.
- `public void poner(K clave, V valor)`: inserta o reemplaza el valor; si al insertar una clave nueva se supera la capacidad, expulsa la menos recientemente usada.
- `public boolean contiene(K clave)`: no cuenta como uso.
- `public int tamanio()`
