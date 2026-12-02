package coopetica.logica;

import coopetica.modelo.Asociado;
import coopetica.modelo.Sucursal;
import java.io.IOException;
import java.time.LocalDate;
import java.util.ArrayList;

/**
 * Reporte de los asociados agrupados por sucursal, con la cantidad de
 * asociados y el total de aportes de cada sucursal.
 */
public class ReporteAsociadosPorSucursal implements Reportable {

    private SucursalServicio servicio;

    /**
     * Crea el reporte de asociados por sucursal.
     *
     * @throws IOException si no se pudieron preparar los archivos de datos
     */
    public ReporteAsociadosPorSucursal() throws IOException {
        servicio = new SucursalServicio();
    }

    /**
     * Devuelve el titulo del reporte.
     *
     * @return el titulo del reporte
     */
    @Override
    public String getTitulo() {
        return "Asociados por sucursal";
    }

    /**
     * Genera el reporte con cada sucursal y sus asociados.
     *
     * @return el contenido del reporte
     * @throws IOException si no se pudieron leer los datos
     */
    @Override
    public String generar() throws IOException {
        ArrayList<Sucursal> sucursales = servicio.listarSucursales();
        StringBuilder texto = new StringBuilder();
        texto.append("CoopeTica R.L. - ").append(getTitulo()).append("\n");
        texto.append("Fecha: ").append(LocalDate.now()).append("\n\n");
        int totalAsociados = 0;
        for (Sucursal sucursal : sucursales) {
            ArrayList<Asociado> asociados = sucursal.getAsociados();
            double totalAportes = 0;
            texto.append(sucursal.getCodigo()).append(" - ").append(sucursal.getNombre())
                    .append("\n");
            if (asociados.isEmpty()) {
                texto.append("   Sin asociados\n");
            }
            for (Asociado asociado : asociados) {
                totalAportes += asociado.getSaldoAportes();
                texto.append("   ").append(asociado).append("\n");
            }
            texto.append("   Asociados: ").append(asociados.size())
                    .append(" | Total de aportes: ").append(String.format("%,.2f", totalAportes))
                    .append("\n\n");
            totalAsociados += asociados.size();
        }
        texto.append("Sucursales: ").append(sucursales.size()).append("\n");
        texto.append("Total de asociados: ").append(totalAsociados).append("\n");
        return texto.toString();
    }
}
