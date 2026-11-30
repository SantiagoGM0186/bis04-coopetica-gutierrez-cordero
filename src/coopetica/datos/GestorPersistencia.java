package coopetica.datos;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Gestor unico de los archivos de datos del sistema. Aplica el patron
 * Singleton: solo existe una instancia, que al crearse verifica que la carpeta
 * y los archivos de datos existan, y los crea si faltan.
 */
public class GestorPersistencia {

    /**
     * Separador de campos en cada linea de los archivos de datos.
     */
    public static final String SEPARADOR = ";";

    /**
     * Archivo de sucursales.
     */
    public static final String ARCHIVO_SUCURSALES = "sucursales.txt";

    /**
     * Archivo de asociados.
     */
    public static final String ARCHIVO_ASOCIADOS = "asociados.txt";

    /**
     * Archivo de cuentas de ahorro y corrientes.
     */
    public static final String ARCHIVO_CUENTAS = "cuentas.txt";

    /**
     * Archivo de prestamos.
     */
    public static final String ARCHIVO_PRESTAMOS = "prestamos.txt";

    /**
     * Archivo de cuotas de los prestamos.
     */
    public static final String ARCHIVO_CUOTAS = "cuotas.txt";

    private static final String CARPETA_DATOS = "datos";

    private static GestorPersistencia instancia;

    private File carpeta;

    private GestorPersistencia() throws IOException {
        carpeta = new File(CARPETA_DATOS);
        verificarArchivos();
    }

    /**
     * Devuelve la unica instancia del gestor. La primera vez la crea y
     * verifica la carpeta y los archivos de datos.
     *
     * @return la instancia del gestor de persistencia
     * @throws IOException si no se pudo crear la carpeta o algun archivo
     */
    public static GestorPersistencia getInstancia() throws IOException {
        if (instancia == null) {
            instancia = new GestorPersistencia();
        }
        return instancia;
    }

    private void verificarArchivos() throws IOException {
        if (!carpeta.exists() && !carpeta.mkdirs()) {
            throw new IOException("No se pudo crear la carpeta de datos.");
        }
        String[] archivos = {ARCHIVO_SUCURSALES, ARCHIVO_ASOCIADOS, ARCHIVO_CUENTAS,
            ARCHIVO_PRESTAMOS, ARCHIVO_CUOTAS};
        for (String nombre : archivos) {
            File archivo = new File(carpeta, nombre);
            if (!archivo.exists()) {
                archivo.createNewFile();
            }
        }
    }

    /**
     * Lee todas las lineas no vacias de un archivo de datos.
     *
     * @param nombreArchivo nombre del archivo dentro de la carpeta de datos
     * @return la lista de lineas del archivo
     * @throws IOException si no se pudo leer el archivo
     */
    public ArrayList<String> leerLineas(String nombreArchivo) throws IOException {
        ArrayList<String> lineas = new ArrayList<>();
        File archivo = new File(carpeta, nombreArchivo);
        try (BufferedReader lector = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = lector.readLine()) != null) {
                if (!linea.trim().isEmpty()) {
                    lineas.add(linea);
                }
            }
        }
        return lineas;
    }

    /**
     * Reemplaza todo el contenido de un archivo de datos por las lineas dadas.
     *
     * @param nombreArchivo nombre del archivo dentro de la carpeta de datos
     * @param lineas lineas que se escriben en el archivo
     * @throws IOException si no se pudo escribir el archivo
     */
    public void escribirLineas(String nombreArchivo, ArrayList<String> lineas) throws IOException {
        File archivo = new File(carpeta, nombreArchivo);
        try (BufferedWriter escritor = new BufferedWriter(new FileWriter(archivo))) {
            for (String linea : lineas) {
                escritor.write(linea);
                escritor.newLine();
            }
        }
    }

    /**
     * Guarda un texto en un archivo elegido por la persona usuaria, por
     * ejemplo un reporte.
     *
     * @param ruta ruta completa del archivo donde se guarda
     * @param contenido texto que se guarda
     * @throws IOException si no se pudo escribir el archivo
     */
    public void guardarArchivo(String ruta, String contenido) throws IOException {
        try (BufferedWriter escritor = new BufferedWriter(new FileWriter(ruta))) {
            escritor.write(contenido);
        }
    }
}
