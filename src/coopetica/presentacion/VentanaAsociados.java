package coopetica.presentacion;

import coopetica.logica.AsociadoServicio;
import coopetica.logica.SucursalServicio;
import coopetica.modelo.Asociado;
import coopetica.modelo.Sucursal;
import java.awt.BorderLayout;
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
 * Ventana del modulo de asociados: registrar un asociado en una sucursal,
 * buscarlo por cedula y listar todos los asociados.
 */
public class VentanaAsociados extends JFrame {

    private AsociadoServicio servicio;
    private SucursalServicio servicioSucursales;
    private ArrayList<Sucursal> sucursales;

    private JTextField campoCedula;
    private JTextField campoNombre;
    private JComboBox<String> comboSucursal;
    private JButton botonRegistrar;
    private JButton botonBuscar;
    private JButton botonListar;
    private JTextArea areaResultados;

    /**
     * Crea la ventana de asociados.
     */
    public VentanaAsociados() {
        sucursales = new ArrayList<>();
        try {
            servicio = new AsociadoServicio();
            servicioSucursales = new SucursalServicio();
            sucursales = servicioSucursales.listarSucursales();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "No se pudieron abrir los archivos de datos.",
                    "Error", JOptionPane.ERROR_MESSAGE);
        }

        setTitle("CoopeTica - Asociados");
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(5, 5));

        campoCedula = new JTextField(15);
        campoNombre = new JTextField(15);
        comboSucursal = new JComboBox<>();
        for (Sucursal sucursal : sucursales) {
            comboSucursal.addItem(sucursal.getCodigo() + " - " + sucursal.getNombre());
        }
        botonRegistrar = new JButton("Registrar asociado");
        botonBuscar = new JButton("Buscar por cedula");
        botonListar = new JButton("Listar asociados");

        JPanel panelRegistro = new JPanel(new GridLayout(0, 2, 5, 5));
        panelRegistro.setBorder(BorderFactory.createTitledBorder("Asociado"));
        panelRegistro.add(new JLabel("Cedula:"));
        panelRegistro.add(campoCedula);
        panelRegistro.add(new JLabel("Nombre:"));
        panelRegistro.add(campoNombre);
        panelRegistro.add(new JLabel("Sucursal:"));
        panelRegistro.add(comboSucursal);
        panelRegistro.add(botonRegistrar);
        panelRegistro.add(botonBuscar);
        panelRegistro.add(botonListar);
        add(panelRegistro, BorderLayout.NORTH);

        areaResultados = new JTextArea(10, 55);
        areaResultados.setEditable(false);
        add(new JScrollPane(areaResultados), BorderLayout.CENTER);

        botonRegistrar.addActionListener(e -> registrar());
        botonBuscar.addActionListener(e -> buscar());
        botonListar.addActionListener(e -> listar());

        pack();
        setLocationRelativeTo(null);
    }

    private void registrar() {
        int indice = comboSucursal.getSelectedIndex();
        if (indice < 0) {
            mostrarAviso("Primero debe registrar una sucursal.");
            return;
        }
        try {
            Asociado asociado = servicio.registrarAsociado(campoCedula.getText(),
                    campoNombre.getText(), sucursales.get(indice).getCodigo());
            JOptionPane.showMessageDialog(this, "Asociado registrado: "
                    + asociado.getNumeroAsociado(), "Asociados", JOptionPane.INFORMATION_MESSAGE);
            campoNombre.setText("");
            areaResultados.setText(asociado.toString());
        } catch (IllegalArgumentException e) {
            mostrarAviso(e.getMessage());
        } catch (IOException e) {
            mostrarError();
        }
    }

    private void buscar() {
        try {
            Asociado asociado = servicio.buscarAsociado(campoCedula.getText());
            Sucursal sucursal = servicio.sucursalDe(asociado.getCedula());
            areaResultados.setText(asociado + "\nSucursal: " + sucursal.getCodigo() + " - "
                    + sucursal.getNombre());
        } catch (IllegalArgumentException e) {
            mostrarAviso(e.getMessage());
        } catch (IOException e) {
            mostrarError();
        }
    }

    private void listar() {
        try {
            ArrayList<Asociado> asociados = servicio.listarAsociados();
            areaResultados.setText("");
            if (asociados.isEmpty()) {
                areaResultados.setText("No hay asociados registrados.");
            }
            for (Asociado asociado : asociados) {
                areaResultados.append(asociado + "\n");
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
