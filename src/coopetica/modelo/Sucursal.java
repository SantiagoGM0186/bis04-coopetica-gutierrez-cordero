package coopetica.modelo;

import java.util.ArrayList;

/**
 * Sucursal de CoopeTica. Agrupa a sus asociados; si la sucursal deja de
 * existir, los asociados siguen existiendo.
 */
public class Sucursal {

    private String codigo;
    private String nombre;
    private ArrayList<Asociado> asociados;

    /**
     * Crea una sucursal sin asociados.
     *
     * @param codigo codigo que identifica la sucursal, no cambia despues de crearla
     * @param nombre nombre de la sucursal
     * @throws IllegalArgumentException si el codigo o el nombre estan vacios
     */
    public Sucursal(String codigo, String nombre) {
        if (codigo == null || codigo.trim().isEmpty()) {
            throw new IllegalArgumentException("El codigo de la sucursal es obligatorio.");
        }
        this.codigo = codigo.trim();
        setNombre(nombre);
        this.asociados = new ArrayList<>();
    }

    /**
     * Devuelve el codigo de la sucursal.
     *
     * @return el codigo
     */
    public String getCodigo() {
        return codigo;
    }

    /**
     * Devuelve el nombre de la sucursal.
     *
     * @return el nombre
     */
    public String getNombre() {
        return nombre;
    }

    /**
     * Cambia el nombre de la sucursal.
     *
     * @param nombre nuevo nombre
     * @throws IllegalArgumentException si el nombre esta vacio
     */
    public void setNombre(String nombre) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la sucursal es obligatorio.");
        }
        this.nombre = nombre.trim();
    }

    /**
     * Devuelve una copia de la lista de asociados de la sucursal.
     *
     * @return los asociados de la sucursal
     */
    public ArrayList<Asociado> getAsociados() {
        return new ArrayList<>(asociados);
    }

    /**
     * Agrega un asociado a la sucursal.
     *
     * @param asociado asociado que se agrega
     * @throws IllegalArgumentException si el asociado es nulo o ya esta en la sucursal
     */
    public void agregarAsociado(Asociado asociado) {
        if (asociado == null) {
            throw new IllegalArgumentException("El asociado es obligatorio.");
        }
        if (asociados.contains(asociado)) {
            throw new IllegalArgumentException("El asociado ya pertenece a esta sucursal.");
        }
        asociados.add(asociado);
    }

    /**
     * Devuelve el codigo, el nombre y la cantidad de asociados.
     *
     * @return el texto con los datos de la sucursal
     */
    @Override
    public String toString() {
        return codigo + " - " + nombre + " - Asociados: " + asociados.size();
    }
}
