package coopetica.modelo;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

/**
 * Pruebas de la jerarquia de cuentas. El mismo metodo retirar se comporta
 * distinto en cada tipo de cuenta.
 */
public class CuentaTest {

    private static final String CEDULA = "101110111";

    /**
     * Un deposito suma el monto al saldo.
     */
    @Test
    public void depositarSumaAlSaldo() {
        Cuenta cuenta = new CuentaAhorro("C-0001", CEDULA, 10000);
        cuenta.depositar(5000);
        assertEquals(15000, cuenta.getSaldo(), 0.01);
    }

    /**
     * Un deposito de cero no se permite.
     */
    @Test(expected = IllegalArgumentException.class)
    public void depositoCeroLanzaExcepcion() {
        new CuentaAhorro("C-0002", CEDULA, 10000).depositar(0);
    }

    /**
     * La cuenta de ahorro no permite retirar mas de lo que tiene.
     */
    @Test(expected = IllegalArgumentException.class)
    public void ahorroNoPermiteSaldoNegativo() {
        Cuenta cuenta = new CuentaAhorro("C-0003", CEDULA, 10000);
        cuenta.retirar(15000);
    }

    /**
     * La cuenta corriente permite quedar en negativo hasta su limite.
     */
    @Test
    public void corrientePermiteSobregiroHastaElLimite() {
        Cuenta cuenta = new CuentaCorriente("C-0004", CEDULA, 10000, 20000);
        cuenta.retirar(25000);
        assertEquals(-15000, cuenta.getSaldo(), 0.01);
    }

    /**
     * La cuenta corriente no permite pasar el limite de sobregiro.
     */
    @Test(expected = IllegalArgumentException.class)
    public void corrienteNoPermitePasarElLimite() {
        Cuenta cuenta = new CuentaCorriente("C-0005", CEDULA, 10000, 20000);
        cuenta.retirar(35000);
    }
}
