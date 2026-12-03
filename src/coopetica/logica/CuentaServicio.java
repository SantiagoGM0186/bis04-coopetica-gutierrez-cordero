package coopetica.logica;

import coopetica.datos.CuentaDAO;
import coopetica.modelo.Cuenta;
import coopetica.modelo.CuentaAhorro;
import coopetica.modelo.CuentaCorriente;
import java.io.IOException;
import java.util.ArrayList;

/**
 * Reglas del modulo de cuentas: abrir cuentas de ahorro y corrientes,
 * consultar saldo, depositar y retirar. Solo se abren cuentas a asociados
 * registrados. Cada cambio se guarda en el archivo.
 */
public class CuentaServicio {

    private CuentaDAO dao;
    private AsociadoServicio asociados;

    /**
     * Crea el servicio de cuentas.
     *
     * @throws IOException si no se pudieron preparar los archivos de datos
     */
    public CuentaServicio() throws IOException {
        dao = new CuentaDAO();
        asociados = new AsociadoServicio();
    }

    /**
     * Abre una cuenta de ahorro para un asociado.
     *
     * @param cedula cedula del asociado
     * @param saldoInicialTexto saldo inicial escrito por la persona usuaria
     * @return la cuenta abierta, con su numero ya asignado
     * @throws IOException si no se pudo guardar
     * @throws IllegalArgumentException si algun dato no es valido o la cedula no es de un asociado registrado
     */
    public Cuenta abrirCuentaAhorro(String cedula, String saldoInicialTexto) throws IOException {
        String cedulaValida = asociados.buscarAsociado(cedula).getCedula();
        double saldo = Validador.decimal(saldoInicialTexto, "saldo inicial");
        ArrayList<Cuenta> cuentas = dao.listar();
        Cuenta cuenta = new CuentaAhorro(siguienteNumero(cuentas), cedulaValida, saldo);
        cuentas.add(cuenta);
        dao.guardar(cuentas);
        return cuenta;
    }

    /**
     * Abre una cuenta corriente para un asociado.
     *
     * @param cedula cedula del asociado
     * @param saldoInicialTexto saldo inicial escrito por la persona usuaria
     * @param limiteTexto limite de sobregiro escrito por la persona usuaria
     * @return la cuenta abierta, con su numero ya asignado
     * @throws IOException si no se pudo guardar
     * @throws IllegalArgumentException si algun dato no es valido o la cedula no es de un asociado registrado
     */
    public Cuenta abrirCuentaCorriente(String cedula, String saldoInicialTexto, String limiteTexto)
            throws IOException {
        String cedulaValida = asociados.buscarAsociado(cedula).getCedula();
        double saldo = Validador.decimal(saldoInicialTexto, "saldo inicial");
        double limite = Validador.decimal(limiteTexto, "limite de sobregiro");
        ArrayList<Cuenta> cuentas = dao.listar();
        Cuenta cuenta = new CuentaCorriente(siguienteNumero(cuentas), cedulaValida, saldo, limite);
        cuentas.add(cuenta);
        dao.guardar(cuentas);
        return cuenta;
    }

    /**
     * Deposita un monto en una cuenta.
     *
     * @param numeroCuenta numero de la cuenta
     * @param montoTexto monto escrito por la persona usuaria
     * @return la cuenta con el saldo actualizado
     * @throws IOException si no se pudo leer o guardar
     * @throws IllegalArgumentException si la cuenta no existe o el monto no es valido
     */
    public Cuenta depositar(String numeroCuenta, String montoTexto) throws IOException {
        double monto = Validador.decimal(montoTexto, "monto");
        ArrayList<Cuenta> cuentas = dao.listar();
        Cuenta cuenta = buscarEn(cuentas, numeroCuenta);
        cuenta.depositar(monto);
        dao.guardar(cuentas);
        return cuenta;
    }

    /**
     * Retira un monto de una cuenta. Cada tipo de cuenta aplica su propia regla.
     *
     * @param numeroCuenta numero de la cuenta
     * @param montoTexto monto escrito por la persona usuaria
     * @return la cuenta con el saldo actualizado
     * @throws IOException si no se pudo leer o guardar
     * @throws IllegalArgumentException si la cuenta no existe, el monto no es valido o el retiro no se permite
     */
    public Cuenta retirar(String numeroCuenta, String montoTexto) throws IOException {
        double monto = Validador.decimal(montoTexto, "monto");
        ArrayList<Cuenta> cuentas = dao.listar();
        Cuenta cuenta = buscarEn(cuentas, numeroCuenta);
        cuenta.retirar(monto);
        dao.guardar(cuentas);
        return cuenta;
    }

    /**
     * Busca una cuenta por su numero, para consultar su saldo.
     *
     * @param numeroCuenta numero de la cuenta
     * @return la cuenta encontrada
     * @throws IOException si no se pudo leer
     * @throws IllegalArgumentException si la cuenta no existe
     */
    public Cuenta consultarCuenta(String numeroCuenta) throws IOException {
        return buscarEn(dao.listar(), numeroCuenta);
    }

    /**
     * Devuelve las cuentas de un asociado.
     *
     * @param cedula cedula del asociado
     * @return la lista de cuentas del asociado, vacia si no tiene
     * @throws IOException si no se pudo leer
     * @throws IllegalArgumentException si la cedula esta vacia
     */
    public ArrayList<Cuenta> cuentasDeAsociado(String cedula) throws IOException {
        String cedulaValida = Validador.obligatorio(cedula, "cedula");
        ArrayList<Cuenta> resultado = new ArrayList<>();
        for (Cuenta cuenta : dao.listar()) {
            if (cuenta.getCedulaAsociado().equals(cedulaValida)) {
                resultado.add(cuenta);
            }
        }
        return resultado;
    }

    private Cuenta buscarEn(ArrayList<Cuenta> cuentas, String numeroCuenta) {
        String numero = Validador.obligatorio(numeroCuenta, "numero de cuenta");
        for (Cuenta cuenta : cuentas) {
            if (cuenta.getNumeroCuenta().equalsIgnoreCase(numero)) {
                return cuenta;
            }
        }
        throw new IllegalArgumentException("No existe la cuenta " + numero + ".");
    }

    private String siguienteNumero(ArrayList<Cuenta> cuentas) {
        int mayor = 0;
        for (Cuenta cuenta : cuentas) {
            int numero = Integer.parseInt(cuenta.getNumeroCuenta().substring(2));
            if (numero > mayor) {
                mayor = numero;
            }
        }
        return String.format("C-%04d", mayor + 1);
    }
}
