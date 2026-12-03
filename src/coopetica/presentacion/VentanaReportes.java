package coopetica.presentacion;

import coopetica.logica.Reportable;
import coopetica.logica.ReporteAsociadosPorSucursal;
import coopetica.logica.ReportePrestamosActivos;
import coopetica.logica.ReporteServicio;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFileChooser;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

/**
 * Ventana del modulo de reportes: ver un reporte en pantalla y guardarlo en
 * el archivo que la persona usuaria elija.
 */
public class VentanaReportes extends JFrame {

    private ReporteServicio servicio;
    private ArrayList<Reportable> reportes;

    private JComboBox<String> comboReportes;
    private JButton botonVer;
    private JButton botonGuardar;
    private JTextArea areaReporte;

    /**
     * Crea la ventana de reportes.
     */
    public VentanaReportes() {
        reportes = new ArrayList<>();
        try {
            servicio = new ReporteServicio();
            reportes.add(new ReportePrestamosActivos());
            reportes.add(new ReporteAsociadosPorSucursal());
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "No se pudieron abrir los archivos de datos.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }

        setTitle("CoopeTica - Reportes");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(5, 5));

        comboReportes = new JComboBox<>();
        for (Reportable reporte : reportes) {
            comboReportes.addItem(reporte.getTitulo());
        }
        botonVer = new JButton("Ver reporte");
        botonGuardar = new JButton("Guardar en archivo...");

        JPanel panelNorte = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelNorte.setBorder(BorderFactory.createTitledBorder("Reporte"));
        panelNorte.add(new JLabel("Reporte:"));
        panelNorte.add(comboReportes);
        panelNorte.add(botonVer);
        panelNorte.add(botonGuardar);
        add(panelNorte, BorderLayout.NORTH);

        areaReporte = new JTextArea(16, 70);
        areaReporte.setEditable(false);
        add(new JScrollPane(areaReporte), BorderLayout.CENTER);

        botonVer.addActionListener(e -> verReporte());
        botonGuardar.addActionListener(e -> guardarReporte());

        pack();
        setLocationRelativeTo(null);
    }

    private Reportable reporteElegido() {
        int indice = comboReportes.getSelectedIndex();
        if (indice < 0) {
            return null;
        }
        return reportes.get(indice);
    }

    private void verReporte() {
        Reportable reporte = reporteElegido();
        if (reporte == null) {
            return;
        }
        try {
            areaReporte.setText(reporte.generar());
        } catch (IOException e) {
            mostrarError("No se pudieron leer los datos del reporte.");
        }
    }

    private void guardarReporte() {
        Reportable reporte = reporteElegido();
        if (reporte == null) {
            return;
        }
        JFileChooser selector = new JFileChooser();
        selector.setDialogTitle("Guardar reporte");
        if (selector.showSaveDialog(this) == JFileChooser.APPROVE_OPTION) {
            try {
                servicio.guardar(reporte, selector.getSelectedFile().getAbsolutePath());
                JOptionPane.showMessageDialog(this, "Reporte guardado correctamente.",
                        "Reportes", JOptionPane.INFORMATION_MESSAGE);
            } catch (IllegalArgumentException e) {
                JOptionPane.showMessageDialog(this, e.getMessage(), "Aviso",
                        JOptionPane.WARNING_MESSAGE);
            } catch (IOException e) {
                mostrarError("No se pudo guardar el reporte.");
            }
        }
    }

    private void mostrarError(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Error", JOptionPane.ERROR_MESSAGE);
    }
}
