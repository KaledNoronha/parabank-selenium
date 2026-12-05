package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagarServicios.ERROR_DE_VALIDACION;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.MENSAJE_ERROR;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.MENSAJE_EXITO;

public class ElMensaje {

    public static Question<String> deExito() {
        return Question.about("el mensaje de registro exitoso")
                .answeredBy(actor -> MENSAJE_EXITO.resolveFor(actor).waitUntilVisible().getText());
    }

    public static Question<String> deError() {
        return Question.about("el mensaje de error del formulario")
                .answeredBy(actor -> MENSAJE_ERROR.resolveFor(actor).waitUntilVisible().getText());
    }

    public static Question<String> deValidacionDelPago(String esperado) {
        return Question.about("el error de validación del pago")
                .answeredBy(actor -> ERROR_DE_VALIDACION.of(esperado).resolveFor(actor).waitUntilVisible().getText().trim());
    }

    private ElMensaje() {
    }
}
