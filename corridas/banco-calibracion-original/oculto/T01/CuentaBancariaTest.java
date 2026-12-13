package tareas;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.*;
public class CuentaBancariaTest {
    @Test public void saldoInicialCero() { assertEquals(0.0, new CuentaBancaria("Ana").getSaldo(), 1e-9); }
    @Test(expected = IllegalArgumentException.class) public void titularVacio() { new CuentaBancaria("  "); }
    @Test public void depositoYRetiro() { CuentaBancaria c = new CuentaBancaria("Ana"); c.depositar(100); c.retirar(30); assertEquals(70.0, c.getSaldo(), 1e-9); }
    @Test(expected = IllegalArgumentException.class) public void depositoNegativo() { new CuentaBancaria("Ana").depositar(-5); }
    @Test public void retiroExcesivoNoCambiaSaldo() { CuentaBancaria c = new CuentaBancaria("Ana"); c.depositar(50); try { c.retirar(80); fail(); } catch (IllegalStateException e) { } assertEquals(50.0, c.getSaldo(), 1e-9); }
    @Test public void formatoMovimientos() { CuentaBancaria c = new CuentaBancaria("Ana"); c.depositar(100); c.retirar(25.5); assertEquals(Arrays.asList("DEPOSITO:100.0", "RETIRO:25.5"), c.getMovimientos()); }
    @Test public void movimientosNoModificables() { CuentaBancaria c = new CuentaBancaria("Ana"); c.depositar(10); try { c.getMovimientos().add("X"); } catch (UnsupportedOperationException e) { } assertEquals(1, c.getMovimientos().size()); }
}
