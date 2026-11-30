package coopetica.datos;

import coopetica.modelo.Cuota;
import coopetica.modelo.Prestamo;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;

/**
 * Lee y guarda los prestamos y sus cuotas. Usa dos archivos:
 * prestamos.txt con numeroPrestamo;cedulaAsociado;monto;plazoMeses;fechaSolicitud;activo
 * y cuotas.txt con numeroPrestamo;numeroCuota;monto;fechaVencimiento;pagada.
 * Las fechas se guardan con el formato AAAA-MM-DD.
 */
public class PrestamoDAO {

    private GestorPersistencia gestor;

    /**
     * Crea el acceso a datos de prestamos.
     *
     * @throws IOException si no se pudieron preparar los archivos de datos
     */
    public PrestamoDAO() throws IOException {
        gestor = GestorPersistencia.getInstancia();
    }

    /**
     * Lee todos los prestamos guardados, cada uno con sus cuotas.
     *
     * @return la lista de prestamos
     * @throws IOException si no se pudo leer algun archivo o alguna linea tiene errores
     */
    public ArrayList<Prestamo> listar() throws IOException {
        ArrayList<String> lineasCuotas = gestor.leerLineas(GestorPersistencia.ARCHIVO_CUOTAS);
        ArrayList<Prestamo> prestamos = new ArrayList<>();
        for (String linea : gestor.leerLineas(GestorPersistencia.ARCHIVO_PRESTAMOS)) {
            String[] datos = linea.split(GestorPersistencia.SEPARADOR);
            try {
                String numero = datos[0];
                ArrayList<Cuota> cuotas = leerCuotas(numero, lineasCuotas);
                prestamos.add(new Prestamo(numero, datos[1], Double.parseDouble(datos[2]),
                        Integer.parseInt(datos[3]), LocalDate.parse(datos[4]),
                        Boolean.parseBoolean(datos[5]), cuotas));
            } catch (IllegalArgumentException | IllegalStateException | DateTimeParseException
                    | ArrayIndexOutOfBoundsException e) {
                throw new IOException("Linea con errores en prestamos.txt: " + linea);
            }
        }
        return prestamos;
    }

    private ArrayList<Cuota> leerCuotas(String numeroPrestamo, ArrayList<String> lineas)
            throws IOException {
        ArrayList<Cuota> cuotas = new ArrayList<>();
        for (String linea : lineas) {
            String[] datos = linea.split(GestorPersistencia.SEPARADOR);
            if (datos[0].equals(numeroPrestamo)) {
                try {
                    Cuota cuota = new Cuota(Integer.parseInt(datos[1]),
                            Double.parseDouble(datos[2]), LocalDate.parse(datos[3]));
                    if (Boolean.parseBoolean(datos[4])) {
                        cuota.marcarPagada();
                    }
                    cuotas.add(cuota);
                } catch (IllegalArgumentException | IllegalStateException | DateTimeParseException
                        | ArrayIndexOutOfBoundsException e) {
                    throw new IOException("Linea con errores en cuotas.txt: " + linea);
                }
            }
        }
        return cuotas;
    }

    /**
     * Guarda la lista completa de prestamos y sus cuotas, reemplazando los archivos.
     *
     * @param prestamos prestamos que se guardan
     * @throws IOException si no se pudo escribir algun archivo
     */
    public void guardar(ArrayList<Prestamo> prestamos) throws IOException {
        String s = GestorPersistencia.SEPARADOR;
        ArrayList<String> lineasPrestamos = new ArrayList<>();
        ArrayList<String> lineasCuotas = new ArrayList<>();
        for (Prestamo p : prestamos) {
            lineasPrestamos.add(p.getNumeroPrestamo() + s + p.getCedulaAsociado() + s
                    + p.getMonto() + s + p.getPlazoMeses() + s + p.getFechaSolicitud() + s
                    + p.estaActivo());
            for (Cuota c : p.getCuotas()) {
                lineasCuotas.add(p.getNumeroPrestamo() + s + c.getNumeroCuota() + s
                        + c.getMonto() + s + c.getFechaVencimiento() + s + c.estaPagada());
            }
        }
        gestor.escribirLineas(GestorPersistencia.ARCHIVO_PRESTAMOS, lineasPrestamos);
        gestor.escribirLineas(GestorPersistencia.ARCHIVO_CUOTAS, lineasCuotas);
    }
}
