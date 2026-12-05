package pe.edu.cibertec.parabank.utils;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pe.edu.cibertec.parabank.models.Cliente;

import java.util.UUID;
import java.util.concurrent.ThreadLocalRandom;

public final class DatosDePrueba {

    private static final Logger LOG = LoggerFactory.getLogger(DatosDePrueba.class);

    public static String usuarioAleatorio() {
        String usuario = "alumno" + ThreadLocalRandom.current().nextInt(100_000, 1_000_000);
        LOG.info("Usuario generado: {}", usuario);
        return usuario;
    }

    // 9 dígitos: no choca con las cuentas de ParaBank (5 dígitos) y cabe en un int por si el servidor lo parsea.
    public static String cuentaAleatoria() {
        return String.valueOf(ThreadLocalRandom.current().nextInt(100_000_000, 1_000_000_000));
    }

    public static String cuentaDistintaDe(String cuenta) {
        String otra;
        do {
            otra = cuentaAleatoria();
        } while (otra.equals(cuenta));
        return otra;
    }

    public static Cliente clienteAleatorio() {
        String clave = UUID.randomUUID().toString().substring(0, 12);
        return new Cliente("Ana", "Perez", "Av. Arequipa 123", "Lima", "Lima", "15001",
                "987654321", "123-45-6789", usuarioAleatorio(), clave, clave);
    }

    private DatosDePrueba() {
    }
}
