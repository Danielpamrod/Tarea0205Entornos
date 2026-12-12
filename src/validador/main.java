package validador;

/**
 * Punto de entrada del programa ValidadorIBAN.
 * Se encarga únicamente de arrancar la interfaz de consola.
 *
 * @author DanielP
 */
public class main {

    /**
     * Método principal que lanza la aplicación.
     *
     * @param args Argumentos de línea de comandos (no utilizados).
     */
    public static void main(String[] args) {
        ConsolaUI ui = new ConsolaUI();
        ui.iniciar();
    }
}