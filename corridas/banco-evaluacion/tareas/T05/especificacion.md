# Tarea T05: clase `ContadorPalabras`

Entrega: un único archivo `ContadorPalabras.java` con `package tareas;` al inicio. Puedes usar cualquier clase de la biblioteca estándar de Java 21.

Implementa la clase pública `ContadorPalabras` en el paquete `tareas`, que analiza un texto.

Una palabra es una secuencia máxima de letras (incluidas letras acentuadas y la ñ, es decir, caracteres para los que `Character.isLetter` es verdadero). Todo lo demás (espacios, dígitos, signos) separa palabras. Las palabras se comparan sin distinguir mayúsculas de minúsculas y se manejan en minúsculas.

API pública requerida:
- `public ContadorPalabras(String texto)`: si `texto` es null lanza `IllegalArgumentException`.
- `public int total()`: número total de palabras.
- `public int distintas()`: número de palabras distintas.
- `public int frecuencia(String palabra)`: veces que aparece la palabra (sin distinguir mayúsculas); 0 si no aparece.
- `public List<String> masFrecuentes(int n)`: las `n` palabras más frecuentes, en minúsculas, ordenadas por frecuencia descendente y, a igual frecuencia, alfabéticamente (orden natural de `String`). Si hay menos de `n` palabras distintas, devuelve todas. Si `n < 0` lanza `IllegalArgumentException`.
