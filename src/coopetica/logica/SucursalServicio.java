package coopetica.logica;

import coopetica.datos.AsociadoDAO;
import coopetica.datos.GestorPersistencia;
import coopetica.datos.SucursalDAO;
import coopetica.modelo.Sucursal;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Reglas del modulo de sucursales: registrar sucursales, listarlas y
 * buscarlas por codigo. El codigo de una sucursal no se puede repetir.
 */
public class SucursalServicio {

    private SucursalDAO sucursalDao;
    private AsociadoDAO asociadoDao;

    /**
     * Crea el servicio de sucursales.
     *
     * @throws IOException si no se pudieron preparar los archivos de datos
     */
    public SucursalServicio() throws IOException {
        sucursalDao = new SucursalDAO();
        asociadoDao = new AsociadoDAO();
    }

    /**
     * Registra una sucursal nueva.
     *
     * @param codigo codigo escrito por la persona usuaria
     * @param nombre nombre escrito por la persona usuaria
     * @return la sucursal registrada
     * @throws IOException si no se pudo leer o guardar
     * @throws IllegalArgumentException si algun dato no es valido o el codigo ya existe
     */
    public Sucursal registrarSucursal(String codigo, String nombre) throws IOException {
        String codigoValido = Validador.obligatorio(codigo, "codigo").toUpperCase();
        String nombreValido = Validador.obligatorio(nombre, "nombre");
        if (codigoValido.contains(GestorPersistencia.SEPARADOR)
                || nombreValido.contains(GestorPersistencia.SEPARADOR)) {
            throw new IllegalArgumentException("Los datos no pueden contener el caracter "
                    + GestorPersistencia.SEPARADOR);
        }
        ArrayList<Sucursal> sucursales = sucursalDao.listar();
        for (Sucursal existente : sucursales) {
            if (existente.getCodigo().equalsIgnoreCase(codigoValido)) {
                throw new IllegalArgumentException("Ya existe una sucursal con el codigo "
                        + codigoValido + ".");
            }
        }
        Sucursal sucursal = new Sucursal(codigoValido, nombreValido);
        sucursales.add(sucursal);
        sucursalDao.guardar(sucursales);
        return sucursal;
    }

    /**
     * Devuelve todas las sucursales, cada una con sus asociados.
     *
     * @return la lista de sucursales
     * @throws IOException si no se pudieron leer los datos
     */
    public ArrayList<Sucursal> listarSucursales() throws IOException {
        ArrayList<Sucursal> sucursales = sucursalDao.listar();
        asociadoDao.cargarEn(sucursales);
        return sucursales;
    }

    /**
     * Busca una sucursal por su codigo.
     *
     * @param codigo codigo de la sucursal
     * @return la sucursal encontrada, con sus asociados
     * @throws IOException si no se pudieron leer los datos
     * @throws IllegalArgumentException si el codigo esta vacio o la sucursal no existe
     */
    public Sucursal buscarSucursal(String codigo) throws IOException {
        String codigoValido = Validador.obligatorio(codigo, "codigo");
        for (Sucursal sucursal : listarSucursales()) {
            if (sucursal.getCodigo().equalsIgnoreCase(codigoValido)) {
                return sucursal;
            }
        }
        throw new IllegalArgumentException("No existe la sucursal " + codigoValido + ".");
    }
}
