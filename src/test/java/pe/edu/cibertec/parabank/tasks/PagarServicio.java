package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.models.Beneficiario;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.interactions.EscribirSiHayValor.en;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagarServicios.*;

public class PagarServicio {

    /** Paga con la verificación de cuenta igual al número de cuenta del beneficiario. */
    public static Performable a(Beneficiario beneficiario, String cuentaOrigen) {
        return Task.where("{0} paga " + beneficiario.monto() + " a " + beneficiario.nombre() + " desde la cuenta " + cuentaOrigen,
                formulario(beneficiario, cuentaOrigen, beneficiario.cuenta()),
                WaitUntil.the(CONFIRMACION, isVisible()).forNoMoreThan(Duration.ofSeconds(15))
        );
    }

    /** Envía el formulario con una verificación de cuenta distinta; el pago no se completa. */
    public static Performable a(Beneficiario beneficiario, String cuentaOrigen, String verificacion) {
        return Task.where("{0} intenta pagar a " + beneficiario.nombre() + " verificando la cuenta " + verificacion,
                formulario(beneficiario, cuentaOrigen, verificacion)
        );
    }

    private static Performable formulario(Beneficiario beneficiario, String cuentaOrigen, String verificacion) {
        return Task.where("{0} rellena y envía el formulario de pago",
                WaitUntil.the(NOMBRE, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                WaitUntil.the(OPCION_ORIGEN.of(cuentaOrigen), isPresent()).forNoMoreThan(Duration.ofSeconds(15)),
                en(NOMBRE, beneficiario.nombre()),
                en(DIRECCION, beneficiario.direccion()),
                en(CIUDAD, beneficiario.ciudad()),
                en(ESTADO, beneficiario.estado()),
                en(CODIGO_POSTAL, beneficiario.codigoPostal()),
                en(TELEFONO, beneficiario.telefono()),
                en(CUENTA, beneficiario.cuenta()),
                en(VERIFICAR_CUENTA, verificacion),
                Enter.theValue(beneficiario.monto().toPlainString()).into(MONTO),
                SelectFromOptions.byValue(cuentaOrigen).from(CUENTA_ORIGEN),
                Click.on(BOTON_ENVIAR)
        );
    }

    private PagarServicio() {
    }
}