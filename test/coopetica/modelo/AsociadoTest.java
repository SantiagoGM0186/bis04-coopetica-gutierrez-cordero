package coopetica.modelo;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotEquals;
import org.junit.Test;

/**
 * Pruebas del asociado: aportes y comparacion por cedula.
 */
public class AsociadoTest {

    /**
     * Un aporte suma el monto al saldo de aportes.
     */
    @Test
    public void depositarAporteSumaAlSaldo() {
        Asociado asociado = new Asociado("101110111", "Ana Mora", "A-0001");
        asociado.depositarAporte(25000);
        asociado.depositarAporte(5000);
        assertEquals(30000, asociado.getSaldoAportes(), 0.01);
    }

    /**
     * Un aporte de cero no se permite.
     */
    @Test(expected = IllegalArgumentException.class)
    public void aporteCeroLanzaExcepcion() {
        new Asociado("101110111", "Ana Mora", "A-0001").depositarAporte(0);
    }

    /**
     * Un retiro resta el monto del saldo de aportes.
     */
    @Test
    public void retirarAporteRestaDelSaldo() {
        Asociado asociado = new Asociado("101110111", "Ana Mora", "A-0001");
        asociado.depositarAporte(20000);
        asociado.retirarAporte(5000);
        assertEquals(15000, asociado.getSaldoAportes(), 0.01);
    }

    /**
     * No se puede retirar mas de lo que hay en aportes.
     */
    @Test(expected = IllegalArgumentException.class)
    public void retiroMayorAlSaldoLanzaExcepcion() {
        Asociado asociado = new Asociado("101110111", "Ana Mora", "A-0001");
        asociado.depositarAporte(10000);
        asociado.retirarAporte(10001);
    }

    /**
     * Dos asociados con la misma cedula son el mismo asociado.
     */
    @Test
    public void mismaCedulaEsIgual() {
        Asociado uno = new Asociado("101110111", "Ana Mora", "A-0001");
        Asociado otro = new Asociado("101110111", "Ana M. Mora", "A-0009");
        assertEquals(uno, otro);
        assertEquals(uno.hashCode(), otro.hashCode());
    }

    /**
     * Asociados con cedula distinta no son iguales.
     */
    @Test
    public void cedulaDistintaNoEsIgual() {
        Asociado uno = new Asociado("101110111", "Ana Mora", "A-0001");
        Asociado otro = new Asociado("202220222", "Ana Mora", "A-0002");
        assertNotEquals(uno, otro);
    }

    /**
     * Un asociado nuevo no tiene prestamo activo.
     */
    @Test
    public void asociadoNuevoSinPrestamo() {
        assertFalse(new Asociado("101110111", "Ana Mora", "A-0001").tienePrestamoActivo());
    }
}
