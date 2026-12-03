package coopetica.presentacion;

import coopetica.logica.SucursalServicio;
import coopetica.modelo.Sucursal;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.io.IOException;
import java.util.ArrayList;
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
 * Ventana del modulo de sucursales: registrar sucursales y listarlas.
 */
public class VentanaSucursales extends JFrame {

    private SucursalServicio servicio;

    private JTextField campoCodigo;
    private JTextField campoNombre;
    private JButton botonRegistrar;
    private JButton botonListar;
    private JTextArea areaResultados;

    /**
     * Crea la ventana de sucursales.
     */
    public VentanaSucursales() {
        try {
            servicio = new SucursalServicio();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "No se pudieron abrir los archivos de datos.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }

        setTitle("CoopeTica - Sucursales");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(5, 5));

        campoCodigo = new JTextField(15);
        campoNombre = new JTextField(15);
        botonRegistrar = new JButton("Registrar sucursal");
        botonListar = new JButton("Listar sucursales");

        JPanel panelRegistro = new JPanel(new GridLayout(0, 2, 5, 5));
        panelRegistro.setBorder(BorderFactory.createTitledBorder("Registrar sucursal"));
        panelRegistro.add(new JLabel("Codigo:"));
        panelRegistro.add(campoCodigo);
        panelRegistro.add(new JLabel("Nombre:"));
        panelRegistro.add(campoNombre);
        panelRegistro.add(botonRegistrar);
        panelRegistro.add(botonListar);
        add(panelRegistro, BorderLayout.NORTH);

        areaResultados = new JTextArea(10, 45);
        areaResultados.setEditable(false);
        add(new JScrollPane(areaResultados), BorderLayout.CENTER);

        botonRegistrar.addActionListener(e -> registrar());
        botonListar.addActionListener(e -> listar());

        pack();
        setLocationRelativeTo(null);
    }

    private void registrar() {
        try {
            Sucursal sucursal = servicio.registrarSucursal(campoCodigo.getText(),
                    campoNombre.getText());
            JOptionPane.showMessageDialog(this, "Sucursal registrada: " + sucursal.getCodigo(),
                    "Sucursales", JOptionPane.INFORMATION_MESSAGE);
            campoCodigo.setText("");
            campoNombre.setText("");
            listar();
        } catch (IllegalArgumentException e) {
            mostrarAviso(e.getMessage());
        } catch (IOException e) {
            mostrarError();
        }
    }

    private void listar() {
        try {
            ArrayList<Sucursal> sucursales = servicio.listarSucursales();
            areaResultados.setText("");
            if (sucursales.isEmpty()) {
                areaResultados.setText("No hay sucursales registradas.");
            }
            for (Sucursal sucursal : sucursales) {
                areaResultados.append(sucursal + "\n");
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
