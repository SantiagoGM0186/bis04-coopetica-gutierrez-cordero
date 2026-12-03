package coopetica.presentacion;

import coopetica.logica.AsociadoServicio;
import coopetica.modelo.Asociado;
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
 * Ventana del modulo de aportes: consultar el saldo de aportes de un asociado
 * y registrar depositos y retiros.
 */
public class VentanaAportes extends JFrame {

    private AsociadoServicio servicio;

    private JTextField campoCedula;
    private JTextField campoMonto;
    private JButton botonConsultar;
    private JButton botonDepositar;
    private JButton botonRetirar;
    private JTextArea areaResultados;

    /**
     * Crea la ventana de aportes.
     */
    public VentanaAportes() {
        try {
            servicio = new AsociadoServicio();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "No se pudieron abrir los archivos de datos.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }

        setTitle("CoopeTica - Aportes");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(5, 5));

        campoCedula = new JTextField(12);
        campoMonto = new JTextField(10);
        botonConsultar = new JButton("Consultar saldo");
        botonDepositar = new JButton("Depositar");
        botonRetirar = new JButton("Retirar");

        JPanel panelOperaciones = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelOperaciones.setBorder(BorderFactory.createTitledBorder("Aportes"));
        panelOperaciones.add(new JLabel("Cedula:"));
        panelOperaciones.add(campoCedula);
        panelOperaciones.add(new JLabel("Monto:"));
        panelOperaciones.add(campoMonto);
        panelOperaciones.add(botonConsultar);
        panelOperaciones.add(botonDepositar);
        panelOperaciones.add(botonRetirar);
        add(panelOperaciones, BorderLayout.NORTH);

        areaResultados = new JTextArea(6, 55);
        areaResultados.setEditable(false);
        add(new JScrollPane(areaResultados), BorderLayout.CENTER);

        botonConsultar.addActionListener(e -> consultar());
        botonDepositar.addActionListener(e -> depositar());
        botonRetirar.addActionListener(e -> retirar());

        pack();
        setLocationRelativeTo(null);
    }

    private void consultar() {
        try {
            Asociado asociado = servicio.buscarAsociado(campoCedula.getText());
            areaResultados.setText(asociado.toString());
        } catch (IllegalArgumentException e) {
            mostrarAviso(e.getMessage());
        } catch (IOException e) {
            mostrarError();
        }
    }

    private void depositar() {
        try {
            Asociado asociado = servicio.depositarAporte(campoCedula.getText(),
                    campoMonto.getText());
            areaResultados.setText("Aporte registrado.\n" + asociado);
            campoMonto.setText("");
        } catch (IllegalArgumentException e) {
            mostrarAviso(e.getMessage());
        } catch (IOException e) {
            mostrarError();
        }
    }

    private void retirar() {
        try {
            Asociado asociado = servicio.retirarAporte(campoCedula.getText(),
                    campoMonto.getText());
            areaResultados.setText("Retiro de aportes realizado.\n" + asociado);
            campoMonto.setText("");
        } catch (IllegalArgumentException e) {
            mostrarAviso(e.getMessage());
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
