package validador;

import java.math.BigInteger;

/**
 * Clase encargada de validar números IBAN según el estándar ISO 13616.
 * <p>
 * Aplica el algoritmo módulo 97 tras mover los 4 primeros caracteres
 * al final y convertir las letras a números (A=10, B=11, ..., Z=35).
 * </p>
 *
 * @author DanielP
 */
public class Validador {

    /** Longitud exacta de un IBAN español. */
    private static final int LONGITUD_IBAN_ES = 24;

    /** Código de país esperado (España). */
    private static final String CODIGO_PAIS = "ES";

    /**
     * Valida un IBAN completo comprobando formato y dígitos de control.
     *
     * @param iban Cadena con el IBAN a validar (puede contener espacios).
     * @return {@code true} si el IBAN es válido, {@code false} en caso contrario.
     */
    public boolean validar(String iban) {
        if (iban == null) {
            return false;
        }

        // 1. Normalizar: quitar espacios y pasar a mayúsculas
        String limpio = iban.replaceAll("\\s+", "").toUpperCase();

        // 2. Comprobaciones básicas de formato
        if (!cumpleFormatoEspanol(limpio)) {
            return false;
        }

        // 3. Comprobación del dígito de control con módulo 97
        return cumpleModulo97(limpio);
    }

    /**
     * Comprueba que el IBAN tenga la longitud, prefijo y estructura
     * alfanumérica correcta para España.
     *
     * @param iban IBAN ya normalizado (sin espacios y en mayúsculas).
     * @return {@code true} si el formato es correcto.
     */
    private boolean cumpleFormatoEspanol(String iban) {
        if (iban.length() != LONGITUD_IBAN_ES) {
            return false;
        }
        if (!iban.startsWith(CODIGO_PAIS)) {
            return false;
        }
        // Solo letras mayúsculas y dígitos
        return iban.matches("[A-Z0-9]+");
    }

    /**
     * Aplica el algoritmo estándar módulo 97 para verificar los dígitos
     * de control del IBAN. (se divide el número entre 97, tiene que dar resto 1)
     *
     * @param iban IBAN ya normalizado y con formato validado.
     * @return {@code true} si el resto de la división entre 97 es 1.
     */
    private boolean cumpleModulo97(String iban) {
        // Mover los 4 primeros caracteres al final
        String reordenado = iban.substring(4) + iban.substring(0, 4);

        // Convertir letras a números (A=10 ... Z=35)
        StringBuilder numerico = new StringBuilder();
        for (char c : reordenado.toCharArray()) {
            if (Character.isLetter(c)) {
                numerico.append(c - 'A' + 10);
            } else {
                numerico.append(c);
            }
        }

        // Calcular módulo 97 con BigInteger (el número es enorme)
        BigInteger numero = new BigInteger(numerico.toString());
        return numero.mod(BigInteger.valueOf(97)).intValue() == 1;
    }
}