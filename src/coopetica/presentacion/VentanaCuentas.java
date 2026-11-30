package coopetica.presentacion;

import coopetica.logica.CuentaServicio;
import coopetica.modelo.Cuenta;
import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.io.IOException;
import java.util.ArrayList;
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
 * Ventana del modulo de cuentas: abrir cuentas de ahorro y corrientes,
 * consultar saldo, depositar y retirar.
 */
public class VentanaCuentas extends JFrame {

    private static final String TIPO_AHORRO = "Ahorro";
    private static final String TIPO_CORRIENTE = "Corriente";

    private CuentaServicio servicio;

    private JTextField campoCedula;
    private JComboBox<String> comboTipo;
    private JTextField campoSaldoInicial;
    private JTextField campoLimite;
    private JButton botonAbrir;
    private JButton botonVerCuentas;

    private JTextField campoNumeroCuenta;
    private JTextField campoMonto;
    private JButton botonConsultar;
    private JButton botonDepositar;
    private JButton botonRetirar;

    private JTextArea areaResultados;

    /**
     * Crea la ventana de cuentas.
     */
    public VentanaCuentas() {
        try {
            servicio = new CuentaServicio();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "No se pudieron abrir los archivos de datos.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }

        setTitle("CoopeTica - Cuentas");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(5, 5));

        campoCedula = new JTextField(15);
        comboTipo = new JComboBox<>(new String[]{TIPO_AHORRO, TIPO_CORRIENTE});
        campoSaldoInicial = new JTextField(15);
        campoLimite = new JTextField(15);
        campoLimite.setEnabled(false);
        botonAbrir = new JButton("Abrir cuenta");
        botonVerCuentas = new JButton("Ver cuentas del asociado");

        JPanel panelApertura = new JPanel(new GridLayout(0, 2, 5, 5));
        panelApertura.setBorder(BorderFactory.createTitledBorder("Abrir cuenta"));
        panelApertura.add(new JLabel("Cedula del asociado:"));
        panelApertura.add(campoCedula);
        panelApertura.add(new JLabel("Tipo de cuenta:"));
        panelApertura.add(comboTipo);
        panelApertura.add(new JLabel("Saldo inicial:"));
        panelApertura.add(campoSaldoInicial);
        panelApertura.add(new JLabel("Limite de sobregiro:"));
        panelApertura.add(campoLimite);
        panelApertura.add(botonAbrir);
        panelApertura.add(botonVerCuentas);

        campoNumeroCuenta = new JTextField(10);
        campoMonto = new JTextField(10);
        botonConsultar = new JButton("Consultar saldo");
        botonDepositar = new JButton("Depositar");
        botonRetirar = new JButton("Retirar");

        JPanel panelOperaciones = new JPanel(new FlowLayout(FlowLayout.LEFT));
        panelOperaciones.setBorder(BorderFactory.createTitledBorder("Operaciones"));
        panelOperaciones.add(new JLabel("Numero de cuenta:"));
        panelOperaciones.add(campoNumeroCuenta);
        panelOperaciones.add(new JLabel("Monto:"));
        panelOperaciones.add(campoMonto);
        panelOperaciones.add(botonConsultar);
        panelOperaciones.add(botonDepositar);
        panelOperaciones.add(botonRetirar);

        JPanel panelNorte = new JPanel(new BorderLayout());
        panelNorte.add(panelApertura, BorderLayout.NORTH);
        panelNorte.add(panelOperaciones, BorderLayout.SOUTH);
        add(panelNorte, BorderLayout.NORTH);

        areaResultados = new JTextArea(10, 55);
        areaResultados.setEditable(false);
        add(new JScrollPane(areaResultados), BorderLayout.CENTER);

        comboTipo.addActionListener(e -> cambiarTipo());
        botonAbrir.addActionListener(e -> abrirCuenta());
        botonVerCuentas.addActionListener(e -> verCuentas());
        botonConsultar.addActionListener(e -> consultarSaldo());
        botonDepositar.addActionListener(e -> depositar());
        botonRetirar.addActionListener(e -> retirar());

        pack();
        setLocationRelativeTo(null);
    }

    private void cambiarTipo() {
        boolean esCorriente = TIPO_CORRIENTE.equals(comboTipo.getSelectedItem());
        campoLimite.setEnabled(esCorriente);
        if (!esCorriente) {
            campoLimite.setText("");
        }
    }

    private void abrirCuenta() {
        try {
            Cuenta cuenta;
            if (TIPO_CORRIENTE.equals(comboTipo.getSelectedItem())) {
                cuenta = servicio.abrirCuentaCorriente(campoCedula.getText(),
                        campoSaldoInicial.getText(), campoLimite.getText());
            } else {
                cuenta = servicio.abrirCuentaAhorro(campoCedula.getText(),
                        campoSaldoInicial.getText());
            }
            JOptionPane.showMessageDialog(this, "Cuenta abierta: " + cuenta.getNumeroCuenta(),
                    "Cuentas", JOptionPane.INFORMATION_MESSAGE);
            campoSaldoInicial.setText("");
            campoLimite.setText("");
            verCuentas();
        } catch (IllegalArgumentException e) {
            mostrarAviso(e.getMessage());
        } catch (IOException e) {
            mostrarError();
        }
    }

    private void verCuentas() {
        try {
            ArrayList<Cuenta> cuentas = servicio.cuentasDeAsociado(campoCedula.getText());
            areaResultados.setText("");
            if (cuentas.isEmpty()) {
                areaResultados.setText("El asociado no tiene cuentas.");
            }
            for (Cuenta cuenta : cuentas) {
                areaResultados.append(cuenta + "\n");
            }
        } catch (IllegalArgumentException e) {
            mostrarAviso(e.getMessage());
        } catch (IOException e) {
            mostrarError();
        }
    }

    private void consultarSaldo() {
        try {
            Cuenta cuenta = servicio.consultarCuenta(campoNumeroCuenta.getText());
            areaResultados.setText(cuenta.toString());
        } catch (IllegalArgumentException e) {
            mostrarAviso(e.getMessage());
        } catch (IOException e) {
            mostrarError();
        }
    }

    private void depositar() {
        try {
            Cuenta cuenta = servicio.depositar(campoNumeroCuenta.getText(), campoMonto.getText());
            areaResultados.setText("Deposito realizado.\n" + cuenta);
            campoMonto.setText("");
        } catch (IllegalArgumentException e) {
            mostrarAviso(e.getMessage());
        } catch (IOException e) {
            mostrarError();
        }
    }

    private void retirar() {
        try {
            Cuenta cuenta = servicio.retirar(campoNumeroCuenta.getText(), campoMonto.getText());
            areaResultados.setText("Retiro realizado.\n" + cuenta);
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
