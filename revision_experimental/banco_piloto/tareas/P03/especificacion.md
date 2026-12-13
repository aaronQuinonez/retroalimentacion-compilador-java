# P03 — SeleccionOfertas

Entrega un único archivo `SeleccionOfertas.java` con el paquete `tareas`, Java 21.

Implementa el método público de instancia `Optional<Oferta> elegir(Collection<Oferta> ofertas, BigDecimal presupuesto)`. El SDK `piloto.base` proporciona el record `Oferta(String proveedor, BigDecimal precio, int plazo)`. No modifiques la colección de entrada.

Rechaza una colección o presupuesto nulos, un presupuesto negativo y cualquier oferta nula, nombre de proveedor nulo o blanco, precio nulo o negativo, o plazo negativo con IllegalArgumentException. Valida todas las ofertas, incluso si su precio las excluye. Entre ofertas cuyo precio numérico no excede el presupuesto, selecciona primero el menor precio, luego el menor plazo y después el proveedor menor en orden natural de String. Si todos esos criterios empatan, conserva el primer objeto. Devuelve Optional vacío si no hay una oferta viable.
