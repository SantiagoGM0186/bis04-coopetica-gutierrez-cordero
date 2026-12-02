package coopetica.presentacion;

import java.awt.BorderLayout;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.SwingConstants;

/**
 * Ventana principal del sistema. Desde aqui se abre la ventana de cada modulo.
 */
public class VentanaPrincipal extends JFrame {

    private JButton botonSucursales;
    private JButton botonAsociados;
    private JButton botonAportes;
    private JButton botonCuentas;
    private JButton botonPrestamos;
    private JButton botonCuotas;
    private JButton botonReportes;

    /**
     * Crea la ventana principal con un boton por modulo.
     */
    public VentanaPrincipal() {
        setTitle("CoopeTica R.L. - Sistema de gestion");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JLabel titulo = new JLabel("CoopeTica R.L.", SwingConstants.CENTER);
        titulo.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));
        add(titulo, BorderLayout.NORTH);

        botonSucursales = new JButton("Sucursales");
        botonAsociados = new JButton("Asociados");
        botonAportes = new JButton("Aportes");
        botonCuentas = new JButton("Cuentas");
        botonPrestamos = new JButton("Prestamos");
        botonCuotas = new JButton("Cuotas");
        botonReportes = new JButton("Reportes");

        JPanel panelBotones = new JPanel(new GridLayout(0, 1, 8, 8));
        panelBotones.setBorder(BorderFactory.createEmptyBorder(10, 40, 20, 40));
        panelBotones.add(botonSucursales);
        panelBotones.add(botonAsociados);
        panelBotones.add(botonAportes);
        panelBotones.add(botonCuentas);
        panelBotones.add(botonPrestamos);
        panelBotones.add(botonCuotas);
        panelBotones.add(botonReportes);
        add(panelBotones, BorderLayout.CENTER);

        botonSucursales.addActionListener(e -> new VentanaSucursales().setVisible(true));
        botonAsociados.addActionListener(e -> new VentanaAsociados().setVisible(true));
        botonAportes.addActionListener(e -> new VentanaAportes().setVisible(true));
        botonCuentas.addActionListener(e -> new VentanaCuentas().setVisible(true));
        botonPrestamos.addActionListener(e -> new VentanaPrestamos().setVisible(true));
        botonCuotas.addActionListener(e -> new VentanaCuotas().setVisible(true));
        botonReportes.addActionListener(e -> new VentanaReportes().setVisible(true));

        pack();
        setLocationRelativeTo(null);
    }
}
