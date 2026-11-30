package coopetica.logica;

import coopetica.datos.GestorPersistencia;
import java.io.IOException;

/**
 * Guarda cualquier reporte en el archivo que la persona usuaria elija.
 */
public class ReporteServicio {

    private GestorPersistencia gestor;

    /**
     * Crea el servicio de reportes.
     *
     * @throws IOException si no se pudieron preparar los archivos de datos
     */
    public ReporteServicio() throws IOException {
        gestor = GestorPersistencia.getInstancia();
    }

    /**
     * Genera un reporte y lo guarda en la ruta indicada.
     *
     * @param reporte reporte que se guarda
     * @param ruta ruta completa del archivo de destino
     * @throws IOException si no se pudo generar o guardar el reporte
     * @throws IllegalArgumentException si no se indico la ruta
     */
    public void guardar(Reportable reporte, String ruta) throws IOException {
        String destino = Validador.obligatorio(ruta, "archivo de destino");
        if (!destino.toLowerCase().endsWith(".txt")) {
            destino = destino + ".txt";
        }
        gestor.guardarArchivo(destino, reporte.generar());
    }
}
