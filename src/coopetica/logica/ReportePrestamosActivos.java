package coopetica.logica;

import coopetica.modelo.Cuota;
import coopetica.modelo.Prestamo;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

/**
 * Reporte del estado de los prestamos activos: monto, plazo, cuotas pagadas y
 * pendientes, y saldo que falta por pagar.
 */
public class ReportePrestamosActivos implements Reportable {

    private PrestamoServicio servicio;

    /**
     * Crea el reporte de prestamos activos.
     *
     * @throws IOException si no se pudieron preparar los archivos de datos
     */
    public ReportePrestamosActivos() throws IOException {
        servicio = new PrestamoServicio();
    }

    /**
     * Devuelve el titulo del reporte.
     *
     * @return el titulo del reporte
     */
    @Override
    public String getTitulo() {
        return "Estado de los prestamos activos";
    }

    /**
     * Genera el reporte con cada prestamo activo y el total pendiente.
     *
     * @return el contenido del reporte
     * @throws IOException si no se pudieron leer los prestamos
     */
    @Override
    public String generar() throws IOException {
        ArrayList<Prestamo> activos = servicio.listarPrestamosActivos();
        StringBuilder texto = new StringBuilder();
        texto.append("CoopeTica R.L. - ").append(getTitulo()).append("\n");
        texto.append("Fecha: ").append(LocalDate.now()).append("\n\n");
        double totalPendiente = 0;
        for (Prestamo p : activos) {
            int pagadas = 0;
            for (Cuota cuota : p.getCuotas()) {
                if (cuota.estaPagada()) {
                    pagadas++;
                }
            }
            double pendiente = servicio.saldoPendiente(p);
            totalPendiente += pendiente;
            texto.append(p.getNumeroPrestamo())
                    .append(" | Asociado: ").append(p.getCedulaAsociado())
                    .append(" | Monto: ").append(String.format("%,.2f", p.getMonto()))
                    .append(" | Plazo: ").append(p.getPlazoMeses()).append(" meses")
                    .append(" | Cuotas pagadas: ").append(pagadas).append(" de ")
                    .append(p.getCuotas().size())
                    .append(" | Pendiente: ").append(String.format("%,.2f", pendiente))
                    .append("\n");
        }
        texto.append("\nPrestamos activos: ").append(activos.size()).append("\n");
        texto.append("Total pendiente de cobro: ").append(String.format("%,.2f", totalPendiente))
                .append("\n");
        return texto.toString();
    }
}
