package coopetica.logica;

/**
 * Convierte y valida el texto que la persona usuaria escribe en las ventanas
 * antes de usarlo. Si el dato no es valido lanza una excepcion con un mensaje
 * que se puede mostrar tal cual.
 */
public class Validador {

    private Validador() {
    }

    /**
     * Revisa que un texto obligatorio no este vacio.
     *
     * @param texto texto escrito por la persona usuaria
     * @param nombreCampo nombre del campo, para el mensaje de error
     * @return el texto sin espacios al inicio ni al final
     * @throws IllegalArgumentException si el texto esta vacio
     */
    public static String obligatorio(String texto, String nombreCampo) {
        if (texto == null || texto.trim().isEmpty()) {
            throw new IllegalArgumentException("El campo " + nombreCampo + " es obligatorio.");
        }
        return texto.trim();
    }

    /**
     * Convierte un texto a numero decimal.
     *
     * @param texto texto escrito por la persona usuaria
     * @param nombreCampo nombre del campo, para el mensaje de error
     * @return el numero convertido
     * @throws IllegalArgumentException si el texto esta vacio o no es numerico
     */
    public static double decimal(String texto, String nombreCampo) {
        String valor = obligatorio(texto, nombreCampo);
        try {
            return Double.parseDouble(valor);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("El campo " + nombreCampo + " debe ser numerico.");
        }
    }

    /**
     * Convierte un texto a numero entero.
     *
     * @param texto texto escrito por la persona usuaria
     * @param nombreCampo nombre del campo, para el mensaje de error
     * @return el numero convertido
     * @throws IllegalArgumentException si el texto esta vacio o no es un numero entero
     */
    public static int entero(String texto, String nombreCampo) {
        String valor = obligatorio(texto, nombreCampo);
        try {
            return Integer.parseInt(valor);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("El campo " + nombreCampo
                    + " debe ser un numero entero.");
        }
    }
}
