package coopetica.datos;

import coopetica.modelo.Cuenta;
import coopetica.modelo.CuentaAhorro;
import coopetica.modelo.CuentaCorriente;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Lee y guarda las cuentas en el archivo cuentas.txt. Cada linea tiene:
 * tipo;numeroCuenta;cedulaAsociado;saldo;limiteSobregiro
 */
public class CuentaDAO {

    private static final String TIPO_AHORRO = "AHORRO";
    private static final String TIPO_CORRIENTE = "CORRIENTE";

    private GestorPersistencia gestor;

    /**
     * Crea el acceso a datos de cuentas.
     *
     * @throws IOException si no se pudo preparar el archivo de datos
     */
    public CuentaDAO() throws IOException {
        gestor = GestorPersistencia.getInstancia();
    }

    /**
     * Lee todas las cuentas guardadas.
     *
     * @return la lista de cuentas
     * @throws IOException si no se pudo leer el archivo o alguna linea tiene errores
     */
    public ArrayList<Cuenta> listar() throws IOException {
        ArrayList<Cuenta> cuentas = new ArrayList<>();
        for (String linea : gestor.leerLineas(GestorPersistencia.ARCHIVO_CUENTAS)) {
            String[] datos = linea.split(GestorPersistencia.SEPARADOR);
            try {
                double saldo = Double.parseDouble(datos[3]);
                if (datos[0].equals(TIPO_AHORRO)) {
                    cuentas.add(new CuentaAhorro(datos[1], datos[2], saldo));
                } else if (datos[0].equals(TIPO_CORRIENTE)) {
                    double limite = Double.parseDouble(datos[4]);
                    CuentaCorriente corriente = new CuentaCorriente(datos[1], datos[2],
                            Math.max(saldo, 0), limite);
                    if (saldo < 0) {
                        corriente.retirar(-saldo);
                    }
                    cuentas.add(corriente);
                } else {
                    throw new IOException("Tipo de cuenta desconocido en cuentas.txt: " + linea);
                }
            } catch (IllegalArgumentException | ArrayIndexOutOfBoundsException e) {
                throw new IOException("Linea con errores en cuentas.txt: " + linea);
            }
        }
        return cuentas;
    }

    /**
     * Guarda la lista completa de cuentas, reemplazando el archivo.
     *
     * @param cuentas cuentas que se guardan
     * @throws IOException si no se pudo escribir el archivo
     */
    public void guardar(ArrayList<Cuenta> cuentas) throws IOException {
        ArrayList<String> lineas = new ArrayList<>();
        for (Cuenta cuenta : cuentas) {
            String tipo = TIPO_AHORRO;
            double limite = 0;
            if (cuenta instanceof CuentaCorriente) {
                tipo = TIPO_CORRIENTE;
                limite = ((CuentaCorriente) cuenta).getLimiteSobregiro();
            }
            lineas.add(tipo + GestorPersistencia.SEPARADOR
                    + cuenta.getNumeroCuenta() + GestorPersistencia.SEPARADOR
                    + cuenta.getCedulaAsociado() + GestorPersistencia.SEPARADOR
                    + cuenta.getSaldo() + GestorPersistencia.SEPARADOR
                    + limite);
        }
        gestor.escribirLineas(GestorPersistencia.ARCHIVO_CUENTAS, lineas);
    }
}
