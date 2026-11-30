package coopetica;

import coopetica.presentacion.VentanaPrincipal;
import javax.swing.SwingUtilities;

/**
 * Punto de entrada del sistema de gestion de CoopeTica.
 */
public class Main {

    /**
     * Abre la ventana principal del sistema.
     *
     * @param args argumentos de la linea de comandos, no se usan
     */
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new VentanaPrincipal().setVisible(true));
    }
}
