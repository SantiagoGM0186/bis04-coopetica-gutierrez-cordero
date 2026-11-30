package coopetica.presentacion;

import coopetica.logica.PrestamoServicio;
import coopetica.modelo.Cuota;
import coopetica.modelo.Prestamo;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.io.IOException;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 * Ventana del modulo de cuotas: listar las cuotas de un prestamo y marcar
 * una cuota como pagada.
 */
public class VentanaCuotas extends JFrame {

    private PrestamoServicio servicio;

    private JTextField campoPrestamo;
    private JTextField campoCuota;
    private JButton botonListar;
    private JButton botonPagar;

    private JTextArea areaResultados;

    /**
     * Crea la ventana de cuotas.
     */
    public VentanaCuotas() {
        try {
            servicio = new PrestamoServicio();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "No se pudieron abrir los archivos de datos.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }

        setTitle("CoopeTica - Cuotas");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(5, 5));

        campoPrestamo = new JTextField(10);
        campoCuota = new JTextField(5);
        botonListar = new JButton("Ver cuotas");
        botonPagar = new JButton("Marcar como pagada");

        JPanel panelNorte = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelNorte.setBorder(BorderFactory.createTitledBorder("Cuotas de un prestamo"));
        panelNorte.add(new JLabel("Numero de prestamo:"));
        panelNorte.add(campoPrestamo);
        panelNorte.add(botonListar);
        panelNorte.add(new JLabel("Numero de cuota:"));
        panelNorte.add(campoCuota);
        panelNorte.add(botonPagar);
        add(panelNorte, BorderLayout.NORTH);

        areaResultados = new JTextArea(14, 60);
        areaResultados.setEditable(false);
        add(new JScrollPane(areaResultados), BorderLayout.CENTER);

        botonListar.addActionListener(e -> listarCuotas());
        botonPagar.addActionListener(e -> pagarCuota());

        pack();
        setLocationRelativeTo(null);
    }

    private void listarCuotas() {
        try {
            Prestamo prestamo = servicio.buscarPrestamo(campoPrestamo.getText());
            mostrarPrestamo(prestamo);
        } catch (IllegalArgumentException e) {
            mostrarAviso(e.getMessage());
        } catch (IOException e) {
            mostrarError();
        }
    }

    private void pagarCuota() {
        try {
            Prestamo prestamo = servicio.pagarCuota(campoPrestamo.getText(), campoCuota.getText());
            JOptionPane.showMessageDialog(this, "Cuota " + campoCuota.getText().trim()
                    + " marcada como pagada.", "Cuotas", JOptionPane.INFORMATION_MESSAGE);
            campoCuota.setText("");
            mostrarPrestamo(prestamo);
        } catch (IllegalArgumentException | IllegalStateException e) {
            mostrarAviso(e.getMessage());
        } catch (IOException e) {
            mostrarError();
        }
    }

    private void mostrarPrestamo(Prestamo prestamo) {
        areaResultados.setText(prestamo + "\n\n");
        for (Cuota cuota : prestamo.getCuotas()) {
            areaResultados.append(cuota + "\n");
        }
        areaResultados.append("\nPendiente de pago: "
                + String.format("%,.2f", servicio.saldoPendiente(prestamo)));
    }

    private void mostrarAviso(String mensaje) {
        JOptionPane.showMessageDialog(this, mensaje, "Aviso", JOptionPane.WARNING_MESSAGE);
    }

    private void mostrarError() {
        JOptionPane.showMessageDialog(this, "No se pudieron leer o guardar los datos.",
                "Error", JOptionPane.ERROR_MESSAGE);
    }
}
