package pe.edu.cibertec.parabank.utils;

import java.math.BigDecimal;
import java.math.RoundingMode;

public final class Dinero {

    // Acepta "$1,234.50" y "1.234,50 $": el último separador con 1-2 dígitos detrás es el decimal.
    public static BigDecimal parsear(String texto) {
        String limpio = texto.replaceAll("[^0-9.,\\-]", "");
        int ultimo = Math.max(limpio.lastIndexOf('.'), limpio.lastIndexOf(','));
        boolean hayDecimales = ultimo >= 0 && limpio.length() - ultimo - 1 <= 2;
        String entero = (hayDecimales ? limpio.substring(0, ultimo) : limpio).replaceAll("[.,]", "");
        String decimales = hayDecimales ? "." + limpio.substring(ultimo + 1) : "";
        if (entero.replace("-", "").isEmpty()) {
            throw new IllegalArgumentException("No es un monto: '" + texto + "'");
        }
        return new BigDecimal(entero + decimales).setScale(2, RoundingMode.HALF_UP);
    }

    private Dinero() {
    }
}
