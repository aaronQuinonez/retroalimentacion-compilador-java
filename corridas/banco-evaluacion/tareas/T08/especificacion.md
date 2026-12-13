# Tarea T08: clase `ValidadorContrasena`

Entrega: un único archivo `ValidadorContrasena.java` con `package tareas;` al inicio. Puedes usar cualquier clase de la biblioteca estándar de Java 21.

Implementa la clase pública `ValidadorContrasena` en el paquete `tareas`, con métodos estáticos para validar contraseñas.

API pública requerida:
- `public static List<String> problemas(String contrasena)`: devuelve la lista de problemas encontrados, en este orden y con estos textos exactos, incluyendo solo los que apliquen:
  1. `"LONGITUD"` si tiene menos de 8 caracteres.
  2. `"MAYUSCULA"` si no contiene ninguna letra mayúscula (`Character.isUpperCase`).
  3. `"MINUSCULA"` si no contiene ninguna letra minúscula (`Character.isLowerCase`).
  4. `"DIGITO"` si no contiene ningún dígito (`Character.isDigit`).
  5. `"ESPACIO"` si contiene algún carácter de espacio en blanco (`Character.isWhitespace`).
  Si `contrasena` es null, devuelve una lista con el único elemento `"NULA"`.
- `public static boolean esValida(String contrasena)`: `true` si y solo si `problemas` devuelve una lista vacía.
