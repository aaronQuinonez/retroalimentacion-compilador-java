# Tarea T01: clase `CuentaBancaria`

Entrega: un único archivo `CuentaBancaria.java` con `package tareas;` al inicio. Puedes usar cualquier clase de la biblioteca estándar de Java 21.

Implementa la clase pública `CuentaBancaria` en el paquete `tareas`.

Representa una cuenta bancaria con saldo en soles.

API pública requerida:
- `public CuentaBancaria(String titular)`: crea la cuenta con saldo 0. Si `titular` es null o está en blanco, lanza `IllegalArgumentException`.
- `public String getTitular()`
- `public double getSaldo()`
- `public void depositar(double monto)`: si `monto <= 0` lanza `IllegalArgumentException`; si no, suma el monto al saldo y registra el movimiento.
- `public void retirar(double monto)`: si `monto <= 0` lanza `IllegalArgumentException`; si `monto` es mayor que el saldo lanza `IllegalStateException` (el saldo no cambia); si no, resta el monto y registra el movimiento.
- `public List<String> getMovimientos()`: devuelve los movimientos en orden cronológico, con el formato `"DEPOSITO:<monto>"` o `"RETIRO:<monto>"`, donde `<monto>` es el resultado de `String.valueOf(monto)` (por ejemplo `"DEPOSITO:100.0"`). La lista devuelta no debe permitir modificar el historial interno.
