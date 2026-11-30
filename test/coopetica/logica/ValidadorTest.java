package coopetica.logica;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

/**
 * Pruebas de la validacion de los datos que se escriben en las ventanas.
 */
public class ValidadorTest {

    /**
     * Un texto numerico se convierte a numero, sin importar los espacios.
     */
    @Test
    public void convierteTextoNumerico() {
        assertEquals(350000.5, Validador.decimal(" 350000.5 ", "monto"), 0.001);
        assertEquals(12, Validador.entero("12", "plazo"));
    }

    /**
     * Un texto que no es numero se rechaza con un mensaje claro.
     */
    @Test(expected = IllegalArgumentException.class)
    public void textoNoNumericoLanzaExcepcion() {
        Validador.decimal("abc", "monto");
    }

    /**
     * Un campo obligatorio vacio se rechaza.
     */
    @Test(expected = IllegalArgumentException.class)
    public void campoVacioLanzaExcepcion() {
        Validador.obligatorio("   ", "cedula");
    }
}
