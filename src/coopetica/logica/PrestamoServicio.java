package coopetica.logica;

import coopetica.datos.PrestamoDAO;
import coopetica.modelo.Cuota;
import coopetica.modelo.Prestamo;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Iterator;

/**
 * Reglas de los modulos de prestamos y cuotas: solicitar un prestamo con la
 * politica de interes elegida, listar sus cuotas y marcarlas como pagadas.
 * Un asociado solo puede tener un prestamo activo a la vez.
 */
public class PrestamoServicio {

    /**
     * Nombre de la politica de interes simple, para mostrar en las ventanas.
     */
    public static final String INTERES_SIMPLE = "Interes simple (12 % anual)";

    /**
     * Nombre de la politica de interes fijo, para mostrar en las ventanas.
     */
    public static final String INTERES_FIJO = "Interes fijo (10 % del monto)";

    private static final double TASA_ANUAL = 0.12;
    private static final double PORCENTAJE_FIJO = 0.10;

    private PrestamoDAO dao;
    private AsociadoServicio asociados;

    /**
     * Crea el servicio de prestamos.
     *
     * @throws IOException si no se pudieron preparar los archivos de datos
     */
    public PrestamoServicio() throws IOException {
        dao = new PrestamoDAO();
        asociados = new AsociadoServicio();
    }

    /**
     * Devuelve los nombres de las politicas de interes disponibles.
     *
     * @return los nombres de las politicas de interes
     */
    public static String[] getPoliticasInteres() {
        return new String[]{INTERES_SIMPLE, INTERES_FIJO};
    }

    /**
     * Crea la estrategia de interes que corresponde al nombre elegido.
     *
     * @param politica nombre de la politica de interes
     * @return la estrategia de interes
     * @throws IllegalArgumentException si la politica no existe
     */
    public EstrategiaInteres crearEstrategia(String politica) {
        if (INTERES_SIMPLE.equals(politica)) {
            return new InteresSimple(TASA_ANUAL);
        }
        if (INTERES_FIJO.equals(politica)) {
            return new InteresFijo(PORCENTAJE_FIJO);
        }
        throw new IllegalArgumentException("Debe elegir una politica de interes.");
    }

    /**
     * Solicita un prestamo. El prestamo genera sus cuotas automaticamente.
     *
     * @param cedula cedula del asociado
     * @param montoTexto monto escrito por la persona usuaria
     * @param plazoTexto plazo en meses escrito por la persona usuaria
     * @param politica nombre de la politica de interes elegida
     * @return el prestamo creado, con sus cuotas
     * @throws IOException si no se pudo leer o guardar
     * @throws IllegalArgumentException si algun dato no es valido, la cedula no es de un asociado registrado o el asociado ya tiene un prestamo activo
     */
    public Prestamo solicitarPrestamo(String cedula, String montoTexto, String plazoTexto,
            String politica) throws IOException {
        String cedulaValida = asociados.buscarAsociado(cedula).getCedula();
        double monto = Validador.decimal(montoTexto, "monto");
        int plazo = Validador.entero(plazoTexto, "plazo");
        EstrategiaInteres estrategia = crearEstrategia(politica);
        ArrayList<Prestamo> prestamos = dao.listar();
        for (Prestamo p : prestamos) {
            if (p.getCedulaAsociado().equals(cedulaValida) && p.estaActivo()) {
                throw new IllegalArgumentException("El asociado ya tiene un prestamo activo: "
                        + p.getNumeroPrestamo() + ".");
            }
        }
        Prestamo prestamo = new Prestamo(siguienteNumero(prestamos), cedulaValida, monto, plazo,
                LocalDate.now(), estrategia);
        prestamos.add(prestamo);
        dao.guardar(prestamos);
        return prestamo;
    }

    /**
     * Devuelve los prestamos que siguen activos.
     *
     * @return la lista de prestamos activos
     * @throws IOException si no se pudo leer
     */
    public ArrayList<Prestamo> listarPrestamosActivos() throws IOException {
        ArrayList<Prestamo> prestamos = dao.listar();
        Iterator<Prestamo> iterador = prestamos.iterator();
        while (iterador.hasNext()) {
            if (!iterador.next().estaActivo()) {
                iterador.remove();
            }
        }
        return prestamos;
    }

    /**
     * Busca un prestamo por su numero.
     *
     * @param numeroPrestamo numero del prestamo
     * @return el prestamo encontrado
     * @throws IOException si no se pudo leer
     * @throws IllegalArgumentException si el prestamo no existe
     */
    public Prestamo buscarPrestamo(String numeroPrestamo) throws IOException {
        return buscarEn(dao.listar(), numeroPrestamo);
    }

    /**
     * Devuelve las cuotas de un prestamo.
     *
     * @param numeroPrestamo numero del prestamo
     * @return la lista de cuotas del prestamo
     * @throws IOException si no se pudo leer
     * @throws IllegalArgumentException si el prestamo no existe
     */
    public ArrayList<Cuota> listarCuotas(String numeroPrestamo) throws IOException {
        return buscarPrestamo(numeroPrestamo).getCuotas();
    }

    /**
     * Marca una cuota de un prestamo como pagada.
     *
     * @param numeroPrestamo numero del prestamo
     * @param numeroCuotaTexto numero de cuota escrito por la persona usuaria
     * @return el prestamo actualizado
     * @throws IOException si no se pudo leer o guardar
     * @throws IllegalArgumentException si el prestamo o la cuota no existen o el dato no es valido
     * @throws IllegalStateException si la cuota ya estaba pagada o el prestamo no esta activo
     */
    public Prestamo pagarCuota(String numeroPrestamo, String numeroCuotaTexto) throws IOException {
        int numeroCuota = Validador.entero(numeroCuotaTexto, "numero de cuota");
        ArrayList<Prestamo> prestamos = dao.listar();
        Prestamo prestamo = buscarEn(prestamos, numeroPrestamo);
        prestamo.pagarCuota(numeroCuota);
        dao.guardar(prestamos);
        return prestamo;
    }

    /**
     * Calcula cuanto falta por pagar de un prestamo, sumando sus cuotas pendientes.
     *
     * @param prestamo prestamo a revisar
     * @return el monto pendiente
     */
    public double saldoPendiente(Prestamo prestamo) {
        double pendiente = 0;
        for (Cuota cuota : prestamo.getCuotas()) {
            if (!cuota.estaPagada()) {
                pendiente += cuota.getMonto();
            }
        }
        return pendiente;
    }

    private Prestamo buscarEn(ArrayList<Prestamo> prestamos, String numeroPrestamo) {
        String numero = Validador.obligatorio(numeroPrestamo, "numero de prestamo");
        for (Prestamo p : prestamos) {
            if (p.getNumeroPrestamo().equalsIgnoreCase(numero)) {
                return p;
            }
        }
        throw new IllegalArgumentException("No existe el prestamo " + numero + ".");
    }

    private String siguienteNumero(ArrayList<Prestamo> prestamos) {
        int mayor = 0;
        for (Prestamo p : prestamos) {
            int numero = Integer.parseInt(p.getNumeroPrestamo().substring(2));
            if (numero > mayor) {
                mayor = numero;
            }
        }
        return String.format("P-%04d", mayor + 1);
    }
}
