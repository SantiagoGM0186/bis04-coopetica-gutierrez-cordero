package coopetica.datos;

import coopetica.modelo.Sucursal;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Lee y guarda las sucursales en el archivo sucursales.txt. Cada linea tiene:
 * codigo;nombre
 */
public class SucursalDAO {

    private GestorPersistencia gestor;

    /**
     * Crea el acceso a datos de sucursales.
     *
     * @throws IOException si no se pudo preparar el archivo de datos
     */
    public SucursalDAO() throws IOException {
        gestor = GestorPersistencia.getInstancia();
    }

    /**
     * Lee todas las sucursales guardadas, todavia sin sus asociados.
     *
     * @return la lista de sucursales
     * @throws IOException si no se pudo leer el archivo o alguna linea tiene errores
     */
    public ArrayList<Sucursal> listar() throws IOException {
        ArrayList<Sucursal> sucursales = new ArrayList<>();
        for (String linea : gestor.leerLineas(GestorPersistencia.ARCHIVO_SUCURSALES)) {
            String[] datos = linea.split(GestorPersistencia.SEPARADOR);
            try {
                sucursales.add(new Sucursal(datos[0], datos[1]));
            } catch (IllegalArgumentException | ArrayIndexOutOfBoundsException e) {
                throw new IOException("Linea con errores en sucursales.txt: " + linea);
            }
        }
        return sucursales;
    }

    /**
     * Guarda la lista completa de sucursales, reemplazando el archivo.
     *
     * @param sucursales sucursales que se guardan
     * @throws IOException si no se pudo escribir el archivo
     */
    public void guardar(ArrayList<Sucursal> sucursales) throws IOException {
        ArrayList<String> lineas = new ArrayList<>();
        for (Sucursal sucursal : sucursales) {
            lineas.add(sucursal.getCodigo() + GestorPersistencia.SEPARADOR + sucursal.getNombre());
        }
        gestor.escribirLineas(GestorPersistencia.ARCHIVO_SUCURSALES, lineas);
    }
}
