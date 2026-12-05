package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;

import pe.edu.cibertec.parabank.userinterfaces.PaginaPagarServicios;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaTransferir.CONFIRMACION;

public class LaConfirmacion {

    public static Question<String> deLaTransferencia() {
        return Question.about("el texto de confirmación de la transferencia")
                .answeredBy(actor -> CONFIRMACION.resolveFor(actor).waitUntilVisible().getText().trim());
    }

    public static Question<String> delPago() {
        return Question.about("el texto de confirmación del pago")
                .answeredBy(actor -> PaginaPagarServicios.CONFIRMACION.resolveFor(actor).waitUntilVisible().getText().trim());
    }

    private LaConfirmacion() {
    }
}
