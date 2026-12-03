package coopetica.modelo;

import java.util.ArrayList;

/**
 * Asociado de CoopeTica. Guarda sus datos personales, su saldo de aportes,
 * sus cuentas y su prestamo activo. Dos asociados son el mismo si tienen la
 * misma cedula.
 */
public class Asociado {

    private String cedula;
    private String nombre;
    private String numeroAsociado;
    private double saldoAportes;
    private ArrayList<Cuenta> cuentas;
    private Prestamo prestamoActivo;

    /**
     * Crea un asociado sin aportes, cuentas ni prestamo.
     *
     * @param cedula cedula del asociado, no cambia despues de crearlo
     * @param nombre nombre completo del asociado
     * @param numeroAsociado numero de asociado asignado por la cooperativa
     * @throws IllegalArgumentException si algun dato esta vacio
     */
    public Asociado(String cedula, String nombre, String numeroAsociado) {
        if (cedula == null || cedula.trim().isEmpty()) {
            throw new IllegalArgumentException("La cedula es obligatoria.");
        }
        if (numeroAsociado == null || numeroAsociado.trim().isEmpty()) {
            throw new IllegalArgumentException("El numero de asociado es obligatorio.");
        }
        this.cedula = cedula.trim();
        this.numeroAsociado = numeroAsociado.trim();
        setNombre(nombre);
        this.saldoAportes = 0;
        this.cuentas = new ArrayList<>();
        this.prestamoActivo = null;
    }

    /**
     * Devuelve la cedula del asociado.
     *
     * @return la cedula
     */
    public String getCedula() {
        return cedula;
    }

    /**
     * Devuelve el nombre del asociado.
     *
     * @return el nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Cambia el nombre del asociado.
     *
     * @param nombre nuevo nombre
     * @throws IllegalArgumentException si el nombre esta vacio
     */
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre es obligatorio.");
        }
        this.nombre = nombre.trim();
    }

    /**
     * Devuelve el numero de asociado.
     *
     * @return el numero de asociado
     */
    public String getNumeroAsociado() {
        return numeroAsociado;
    }

    /**
     * Devuelve el saldo acumulado de aportes.
     *
     * @return el saldo de aportes
     */
    public double getSaldoAportes() {
        return saldoAportes;
    }

    /**
     * Registra un aporte del asociado.
     *
     * @param monto monto del aporte, debe ser mayor que cero
     * @throws IllegalArgumentException si el monto es cero o negativo
     */
    public void depositarAporte(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto del aporte debe ser mayor que cero.");
        }
        saldoAportes += monto;
    }

    /**
     * Retira un monto del saldo de aportes.
     *
     * @param monto monto a retirar, debe ser mayor que cero
     * @throws IllegalArgumentException si el monto no es valido o es mayor que el saldo de aportes
     */
    public void retirarAporte(double monto) {
        if (monto <= 0) {
            throw new IllegalArgumentException("El monto del retiro debe ser mayor que cero.");
        }
        if (monto > saldoAportes) {
            throw new IllegalArgumentException("El retiro no puede ser mayor que el saldo de aportes.");
        }
        saldoAportes -= monto;
    }

    /**
     * Devuelve una copia de la lista de cuentas del asociado.
     *
     * @return las cuentas del asociado
     */
    public ArrayList<Cuenta> getCuentas() {
        return new ArrayList<>(cuentas);
    }

    /**
     * Agrega una cuenta al asociado.
     *
     * @param cuenta cuenta que se agrega
     * @throws IllegalArgumentException si la cuenta es nula o pertenece a otra cedula
     */
    public void agregarCuenta(Cuenta cuenta) {
        if (cuenta == null) {
            throw new IllegalArgumentException("La cuenta es obligatoria.");
        }
        if (!cuenta.getCedulaAsociado().equals(cedula)) {
            throw new IllegalArgumentException("La cuenta pertenece a otro asociado.");
        }
        cuentas.add(cuenta);
    }

    /**
     * Devuelve el prestamo activo del asociado.
     *
     * @return el prestamo activo, o null si no tiene
     */
    public Prestamo getPrestamoActivo() {
        return prestamoActivo;
    }

    /**
     * Asigna un prestamo al asociado. Solo puede tener uno activo a la vez.
     *
     * @param prestamo prestamo que se asigna
     * @throws IllegalArgumentException si el prestamo es nulo o el asociado ya tiene uno activo
     */
    public void asignarPrestamo(Prestamo prestamo) {
        if (prestamo == null) {
            throw new IllegalArgumentException("El prestamo es obligatorio.");
        }
        if (tienePrestamoActivo()) {
            throw new IllegalArgumentException("El asociado ya tiene un prestamo activo.");
        }
        prestamoActivo = prestamo;
    }

    /**
     * Indica si el asociado tiene un prestamo activo.
     *
     * @return true si tiene un prestamo activo
     */
    public boolean tienePrestamoActivo() {
        return prestamoActivo != null && prestamoActivo.estaActivo();
    }

    /**
     * Compara dos asociados por su cedula.
     *
     * @param objeto objeto que se compara
     * @return true si el otro objeto es un asociado con la misma cedula
     */
    @Override
    public boolean equals(Object objeto) {
        if (this == objeto) {
            return true;
        }
        if (!(objeto instanceof Asociado)) {
            return false;
        }
        Asociado otro = (Asociado) objeto;
        return cedula.equals(otro.cedula);
    }

    /**
     * Calcula el codigo hash a partir de la cedula, igual que equals.
     *
     * @return el codigo hash del asociado
     */
    @Override
    public int hashCode() {
        return cedula.hashCode();
    }

    /**
     * Devuelve el numero, la cedula, el nombre y el saldo de aportes.
     *
     * @return el texto con los datos del asociado
     */
    @Override
    public String toString() {
        return numeroAsociado + " - " + cedula + " - " + nombre
                + " - Aportes: " + String.format("%,.2f", saldoAportes);
    }
}
