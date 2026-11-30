package coopetica.logica;

import java.io.IOException;

/**
 * Reporte del sistema que se puede ver en pantalla y guardar en un archivo.
 * Cada reporte implementa su propio contenido, y la ventana de reportes los
 * trata a todos igual.
 */
public interface Reportable {

    /**
     * Devuelve el titulo del reporte.
     *
     * @return el titulo del reporte
     */
    String getTitulo();

    /**
     * Genera el texto completo del reporte con los datos actuales.
     *
     * @return el contenido del reporte
     * @throws IOException si no se pudieron leer los datos
     */
    String generar() throws IOException;
}
