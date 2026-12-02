package coopetica.modelo;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

/**
 * Pruebas de la sucursal y su lista de asociados.
 */
public class SucursalTest {

    /**
     * Agregar un asociado aumenta la lista de la sucursal.
     */
    @Test
    public void agregarAsociadoAumentaLaLista() {
        Sucursal sucursal = new Sucursal("S-01", "San Jose Centro");
        sucursal.agregarAsociado(new Asociado("101110111", "Ana Mora", "A-0001"));
        sucursal.agregarAsociado(new Asociado("202220222", "Luis Solano", "A-0002"));
        assertEquals(2, sucursal.getAsociados().size());
    }

    /**
     * No se puede agregar dos veces la misma cedula a una sucursal.
     */
    @Test(expected = IllegalArgumentException.class)
    public void asociadoRepetidoLanzaExcepcion() {
        Sucursal sucursal = new Sucursal("S-01", "San Jose Centro");
        sucursal.agregarAsociado(new Asociado("101110111", "Ana Mora", "A-0001"));
        sucursal.agregarAsociado(new Asociado("101110111", "Ana Mora", "A-0002"));
    }

    /**
     * La lista que se devuelve es una copia: modificarla no cambia la sucursal.
     */
    @Test
    public void getAsociadosDevuelveCopia() {
        Sucursal sucursal = new Sucursal("S-01", "San Jose Centro");
        sucursal.getAsociados().add(new Asociado("101110111", "Ana Mora", "A-0001"));
        assertEquals(0, sucursal.getAsociados().size());
    }

    /**
     * Una sucursal sin nombre no se puede crear.
     */
    @Test(expected = IllegalArgumentException.class)
    public void nombreVacioLanzaExcepcion() {
        new Sucursal("S-01", " ");
    }
}
