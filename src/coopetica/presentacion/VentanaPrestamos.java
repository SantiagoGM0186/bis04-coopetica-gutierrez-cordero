package coopetica.presentacion;

import coopetica.logica.PrestamoServicio;
import coopetica.modelo.Cuota;
import coopetica.modelo.Prestamo;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.io.IOException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 * Ventana del modulo de prestamos: solicitar un prestamo eligiendo la
 * politica de interes y ver los prestamos activos.
 */
public class VentanaPrestamos extends JFrame {

    private PrestamoServicio servicio;

    private JTextField campoCedula;
    private JTextField campoMonto;
    private JTextField campoPlazo;
    private JComboBox<String> comboInteres;
    private JButton botonSolicitar;
    private JButton botonActivos;

    private JTextArea areaResultados;

    /**
     * Crea la ventana de prestamos.
     */
    public VentanaPrestamos() {
        try {
            servicio = new PrestamoServicio();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "No se pudieron abrir los archivos de datos.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }

        setTitle("CoopeTica - Prestamos");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(5, 5));

        campoCedula = new JTextField(15);
        campoMonto = new JTextField(15);
        campoPlazo = new JTextField(15);
        comboInteres = new JComboBox<>(PrestamoServicio.getPoliticasInteres());
        botonSolicitar = new JButton("Solicitar prestamo");
        botonActivos = new JButton("Ver prestamos activos");

        JPanel panelFormulario = new JPanel(new GridLayout(0, 2, 5, 5));
        panelFormulario.setBorder(BorderFactory.createTitledBorder("Solicitar prestamo"));
        panelFormulario.add(new JLabel("Cedula del asociado:"));
        panelFormulario.add(campoCedula);
        panelFormulario.add(new JLabel("Monto:"));
        panelFormulario.add(campoMonto);
        panelFormulario.add(new JLabel("Plazo en meses:"));
        panelFormulario.add(campoPlazo);
        panelFormulario.add(new JLabel("Politica de interes:"));
        panelFormulario.add(comboInteres);
        panelFormulario.add(botonSolicitar);
        panelFormulario.add(botonActivos);
        add(panelFormulario, BorderLayout.NORTH);

        areaResultados = new JTextArea(14, 60);
        areaResultados.setEditable(false);
        add(new JScrollPane(areaResultados), BorderLayout.CENTER);

        botonSolicitar.addActionListener(e -> solicitar());
        botonActivos.addActionListener(e -> verActivos());

        pack();
        setLocationRelativeTo(null);
    }

    private void solicitar() {
        try {
            Prestamo prestamo = servicio.solicitarPrestamo(campoCedula.getText(),
                    campoMonto.getText(), campoPlazo.getText(),
                    (String) comboInteres.getSelectedItem());
            JOptionPane.showMessageDialog(this, "Prestamo aprobado: "
                    + prestamo.getNumeroPrestamo() + "\nSe generaron "
                    + prestamo.getCuotas().size() + " cuotas.",
                    "Prestamos", JOptionPane.INFORMATION_MESSAGE);
            campoMonto.setText("");
            campoPlazo.setText("");
            areaResultados.setText(prestamo + "\n\n");
            for (Cuota cuota : prestamo.getCuotas()) {
                areaResultados.append(cuota + "\n");
            }
        } catch (IllegalArgumentException e) {
            mostrarAviso(e.getMessage());
        } catch (IOException e) {
            mostrarError();
        }
    }

    private void verActivos() {
        try {
            areaResultados.setText("");
            for (Prestamo prestamo : servicio.listarPrestamosActivos()) {
                areaResultados.append(prestamo + "\n");
            }
            if (areaResultados.getText().isEmpty()) {
                areaResultados.setText("No hay prestamos activos.");
            }
        } catch (IOException e) {
            mostrarError();
        }
    }

    private void mostrarAviso(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Aviso", JOptionPane.WARNING_MESSAGE);
    }

    private void mostrarError() {
        JOptionPane.showMessageDialog(this, "No se pudieron leer o guardar los datos.",
                "Error", JOptionPane.ERROR_MESSAGE);
    }
}
