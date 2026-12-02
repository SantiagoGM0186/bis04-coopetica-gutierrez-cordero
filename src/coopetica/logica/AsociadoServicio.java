package coopetica.logica;

import coopetica.datos.AsociadoDAO;
import coopetica.datos.GestorPersistencia;
import coopetica.datos.SucursalDAO;
import coopetica.modelo.Asociado;
import coopetica.modelo.Sucursal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

/**
 * Reglas de los modulos de asociados y aportes: registrar asociados en una
 * sucursal, buscarlos, listarlos y registrar depositos y retiros de aportes.
 * La cedula no se puede repetir y cada asociado pertenece a una sola sucursal.
 */
public class AsociadoServicio {

    private SucursalDAO sucursalDao;
    private AsociadoDAO asociadoDao;

    /**
     * Crea el servicio de asociados.
     *
     * @throws IOException si no se pudieron preparar los archivos de datos
     */
    public AsociadoServicio() throws IOException {
        sucursalDao = new SucursalDAO();
        asociadoDao = new AsociadoDAO();
    }

    /**
     * Registra un asociado nuevo en una sucursal. El numero de asociado se
     * asigna automaticamente.
     *
     * @param cedula cedula escrita por la persona usuaria
     * @param nombre nombre escrito por la persona usuaria
     * @param codigoSucursal codigo de la sucursal elegida
     * @return el asociado registrado
     * @throws IOException si no se pudo leer o guardar
     * @throws IllegalArgumentException si algun dato no es valido, la cedula ya existe o la sucursal no existe
     */
    public Asociado registrarAsociado(String cedula, String nombre, String codigoSucursal)
            throws IOException {
        String cedulaValida = Validador.obligatorio(cedula, "cedula");
        String nombreValido = Validador.obligatorio(nombre, "nombre");
        String codigoValido = Validador.obligatorio(codigoSucursal, "sucursal");
        if (cedulaValida.contains(GestorPersistencia.SEPARADOR)
                || nombreValido.contains(GestorPersistencia.SEPARADOR)) {
            throw new IllegalArgumentException("Los datos no pueden contener el caracter "
                    + GestorPersistencia.SEPARADOR);
        }
        ArrayList<Sucursal> sucursales = cargar();
        if (buscarEn(sucursales, cedulaValida) != null) {
            throw new IllegalArgumentException("Ya existe un asociado con la cedula "
                    + cedulaValida + ".");
        }
        Sucursal destino = null;
        for (Sucursal sucursal : sucursales) {
            if (sucursal.getCodigo().equalsIgnoreCase(codigoValido)) {
                destino = sucursal;
            }
        }
        if (destino == null) {
            throw new IllegalArgumentException("No existe la sucursal " + codigoValido + ".");
        }
        Asociado asociado = new Asociado(cedulaValida, nombreValido, siguienteNumero(sucursales));
        destino.agregarAsociado(asociado);
        asociadoDao.guardar(sucursales);
        return asociado;
    }

    /**
     * Busca un asociado por su cedula.
     *
     * @param cedula cedula del asociado
     * @return el asociado encontrado
     * @throws IOException si no se pudieron leer los datos
     * @throws IllegalArgumentException si la cedula esta vacia o el asociado no existe
     */
    public Asociado buscarAsociado(String cedula) throws IOException {
        String cedulaValida = Validador.obligatorio(cedula, "cedula");
        Asociado asociado = buscarEn(cargar(), cedulaValida);
        if (asociado == null) {
            throw new IllegalArgumentException("No existe un asociado con la cedula "
                    + cedulaValida + ".");
        }
        return asociado;
    }

    /**
     * Devuelve la sucursal a la que pertenece un asociado.
     *
     * @param cedula cedula del asociado
     * @return la sucursal del asociado
     * @throws IOException si no se pudieron leer los datos
     * @throws IllegalArgumentException si la cedula esta vacia o el asociado no existe
     */
    public Sucursal sucursalDe(String cedula) throws IOException {
        String cedulaValida = Validador.obligatorio(cedula, "cedula");
        for (Sucursal sucursal : cargar()) {
            for (Asociado asociado : sucursal.getAsociados()) {
                if (asociado.getCedula().equals(cedulaValida)) {
                    return sucursal;
                }
            }
        }
        throw new IllegalArgumentException("No existe un asociado con la cedula "
                + cedulaValida + ".");
    }

    /**
     * Devuelve todos los asociados de todas las sucursales.
     *
     * @return la lista de asociados
     * @throws IOException si no se pudieron leer los datos
     */
    public ArrayList<Asociado> listarAsociados() throws IOException {
        ArrayList<Asociado> resultado = new ArrayList<>();
        for (Sucursal sucursal : cargar()) {
            resultado.addAll(sucursal.getAsociados());
        }
        return resultado;
    }

    /**
     * Registra un aporte de un asociado.
     *
     * @param cedula cedula del asociado
     * @param montoTexto monto escrito por la persona usuaria
     * @return el asociado con el saldo de aportes actualizado
     * @throws IOException si no se pudo leer o guardar
     * @throws IllegalArgumentException si el asociado no existe o el monto no es valido
     */
    public Asociado depositarAporte(String cedula, String montoTexto) throws IOException {
        double monto = Validador.decimal(montoTexto, "monto");
        String cedulaValida = Validador.obligatorio(cedula, "cedula");
        ArrayList<Sucursal> sucursales = cargar();
        Asociado asociado = buscarEn(sucursales, cedulaValida);
        if (asociado == null) {
            throw new IllegalArgumentException("No existe un asociado con la cedula "
                    + cedulaValida + ".");
        }
        asociado.depositarAporte(monto);
        asociadoDao.guardar(sucursales);
        return asociado;
    }

    /**
     * Retira un monto de los aportes de un asociado. El saldo no puede quedar negativo.
     *
     * @param cedula cedula del asociado
     * @param montoTexto monto escrito por la persona usuaria
     * @return el asociado con el saldo de aportes actualizado
     * @throws IOException si no se pudo leer o guardar
     * @throws IllegalArgumentException si el asociado no existe, el monto no es valido o supera el saldo
     */
    public Asociado retirarAporte(String cedula, String montoTexto) throws IOException {
        double monto = Validador.decimal(montoTexto, "monto");
        String cedulaValida = Validador.obligatorio(cedula, "cedula");
        ArrayList<Sucursal> sucursales = cargar();
        Asociado asociado = buscarEn(sucursales, cedulaValida);
        if (asociado == null) {
            throw new IllegalArgumentException("No existe un asociado con la cedula "
                    + cedulaValida + ".");
        }
        asociado.retirarAporte(monto);
        asociadoDao.guardar(sucursales);
        return asociado;
    }

    private ArrayList<Sucursal> cargar() throws IOException {
        ArrayList<Sucursal> sucursales = sucursalDao.listar();
        asociadoDao.cargarEn(sucursales);
        return sucursales;
    }

    private Asociado buscarEn(ArrayList<Sucursal> sucursales, String cedula) {
        for (Sucursal sucursal : sucursales) {
            Iterator<Asociado> iterador = sucursal.getAsociados().iterator();
            while (iterador.hasNext()) {
                Asociado asociado = iterador.next();
                if (asociado.getCedula().equals(cedula)) {
                    return asociado;
                }
            }
        }
        return null;
    }

    private String siguienteNumero(ArrayList<Sucursal> sucursales) {
        int mayor = 0;
        for (Sucursal sucursal : sucursales) {
            for (Asociado asociado : sucursal.getAsociados()) {
                int numero = Integer.parseInt(asociado.getNumeroAsociado().substring(2));
                if (numero > mayor) {
                    mayor = numero;
                }
            }
        }
        return String.format("A-%04d", mayor + 1);
    }
}
