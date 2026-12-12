package validador;

import java.util.Scanner;

/**
 * Clase responsable de toda la interacción con el usuario por consola.
 * Pide el IBAN, muestra el resultado y gestiona el bucle de repetición.
 *
 * @author TuNombre
 * @version 1.0
 */
public class ConsolaUI {

    private final Scanner scanner;
    private final Validador validador;

    /**
     * Constructor que inicializa el escáner y el validador.
     */
    public ConsolaUI() {
        this.scanner = new Scanner(System.in);
        this.validador = new Validador();
    }

    /**
     * Inicia el bucle principal de la aplicación.
     * Solicita IBANs hasta que el usuario decida salir.
     */
    public void iniciar() {
        System.out.println("========================================");
        System.out.println("     VALIDADOR DE IBAN (ESPAÑA)");
        System.out.println("========================================");

        boolean continuar = true;
        while (continuar) {
            System.out.print("\nIntroduce un IBAN: ");
            String iban = scanner.nextLine();

            boolean esValido = validador.validar(iban);

            if (esValido) {
                System.out.println("✅ El IBAN es CORRECTO.");
            } else {
                System.out.println("❌ El IBAN NO es válido.");
            }

            continuar = preguntarContinuar();
        }

        System.out.println("\nPrograma finalizado. ¡Hasta pronto!");
        scanner.close();
    }

    /**
     * Pregunta al usuario si desea validar otro IBAN.
     *
     * @return {@code true} si el usuario responde afirmativamente.
     */
    private boolean preguntarContinuar() {
        while (true) {
            System.out.print("¿Deseas validar otro IBAN? (s/n): ");
            String resp = scanner.nextLine().trim().toLowerCase();
            if (resp.equals("s") || resp.equals("si") || resp.equals("sí")) {
                return true;
            }
            if (resp.equals("n") || resp.equals("no")) {
                return false;
            }
            System.out.println("Respuesta no válida. Introduce 's' o 'n'.");
        }
    }
}