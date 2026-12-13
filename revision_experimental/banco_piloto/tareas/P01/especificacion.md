# P01 — BalanceKardex

Entrega un único archivo `BalanceKardex.java` con el paquete `tareas`, Java 21.

Un kardex combina entradas y salidas en el orden recibido. Implementa `consolidar`, método público de instancia que recibe `List<? extends Evento>` y devuelve `Map<String,Integer>`. Los SDK compilados están en `piloto.base`. Allí, `Evento` es una interfaz sellada con los records anidados `Evento.Entrada(String sku,int unidades)` y `Evento.Salida(String sku,int unidades)`. Cada evento cambia un solo saldo, inicialmente cero.

Rechaza con IllegalArgumentException los valores nulos, SKU blancos y cantidades no positivas. Una salida que deje saldo negativo lanza IllegalStateException inmediatamente, incluso si luego habría una entrada. Si una entrada desborda el entero, lanza ArithmeticException. Devuelve un resultado inmutable, ordenado por la primera aparición de cada SKU y con sus saldos en cero incluidos. Cada llamada parte de cero.
