package coopetica.datos;

import coopetica.modelo.Asociado;
import coopetica.modelo.Sucursal;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Lee y guarda los asociados en el archivo asociados.txt. Cada linea tiene:
 * cedula;nombre;numeroAsociado;saldoAportes;codigoSucursal
 */
public class AsociadoDAO {

    private GestorPersistencia gestor;

    /**
     * Crea el acceso a datos de asociados.
     *
     * @throws IOException si no se pudo preparar el archivo de datos
     */
    public AsociadoDAO() throws IOException {
        gestor = GestorPersistencia.getInstancia();
    }

    /**
     * Lee los asociados guardados y agrega cada uno a su sucursal.
     *
     * @param sucursales sucursales ya leidas, donde se colocan los asociados
     * @throws IOException si no se pudo leer el archivo, alguna linea tiene errores
     *         o un asociado apunta a una sucursal que no existe
     */
    public void cargarEn(ArrayList<Sucursal> sucursales) throws IOException {
        for (String linea : gestor.leerLineas(GestorPersistencia.ARCHIVO_ASOCIADOS)) {
            String[] datos = linea.split(GestorPersistencia.SEPARADOR);
            try {
                Asociado asociado = new Asociado(datos[0], datos[1], datos[2]);
                double saldoAportes = Double.parseDouble(datos[3]);
                if (saldoAportes > 0) {
                    asociado.depositarAporte(saldoAportes);
                }
                Sucursal sucursal = buscarSucursal(sucursales, datos[4]);
                if (sucursal == null) {
                    throw new IOException("Sucursal inexistente en asociados.txt: " + linea);
                }
                sucursal.agregarAsociado(asociado);
            } catch (IllegalArgumentException | ArrayIndexOutOfBoundsException e) {
                throw new IOException("Linea con errores en asociados.txt: " + linea);
            }
        }
    }

    /**
     * Guarda todos los asociados de todas las sucursales, reemplazando el archivo.
     *
     * @param sucursales sucursales con sus asociados
     * @throws IOException si no se pudo escribir el archivo
     */
    public void guardar(ArrayList<Sucursal> sucursales) throws IOException {
        ArrayList<String> lineas = new ArrayList<>();
        for (Sucursal sucursal : sucursales) {
            for (Asociado asociado : sucursal.getAsociados()) {
                lineas.add(asociado.getCedula() + GestorPersistencia.SEPARADOR
                        + asociado.getNombre() + GestorPersistencia.SEPARADOR
                        + asociado.getNumeroAsociado() + GestorPersistencia.SEPARADOR
                        + asociado.getSaldoAportes() + GestorPersistencia.SEPARADOR
                        + sucursal.getCodigo());
            }
        }
        gestor.escribirLineas(GestorPersistencia.ARCHIVO_ASOCIADOS, lineas);
    }

    private Sucursal buscarSucursal(ArrayList<Sucursal> sucursales, String codigo) {
        for (Sucursal sucursal : sucursales) {
            if (sucursal.getCodigo().equals(codigo)) {
                return sucursal;
            }
        }
        return null;
    }
}
