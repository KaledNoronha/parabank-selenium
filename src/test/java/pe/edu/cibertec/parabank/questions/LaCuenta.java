package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaAbrirCuenta.NUEVA_CUENTA;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaResumenCuentas.CUENTA_PRINCIPAL;

public class LaCuenta {

    public static Question<String> principal() {
        return Question.about("el número de la cuenta principal")
                .answeredBy(actor -> CUENTA_PRINCIPAL.resolveFor(actor).waitUntilVisible().getText().trim());
    }

    public static Question<String> nueva() {
        return Question.about("el número de la nueva cuenta")
                .answeredBy(actor -> NUEVA_CUENTA.resolveFor(actor).waitUntilVisible().getText().trim());
    }

    private LaCuenta() {
    }
}
