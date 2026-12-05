package pe.edu.cibertec.parabank.questions;

import net.serenitybdd.screenplay.Question;
import pe.edu.cibertec.parabank.utils.Dinero;

import java.math.BigDecimal;

import static pe.edu.cibertec.parabank.userinterfaces.PaginaResumenCuentas.SALDO_DE_CUENTA;

public class ElSaldo {

    public static Question<BigDecimal> deLaCuenta(String cuenta) {
        return Question.about("el saldo de la cuenta " + cuenta + " en el resumen")
                .answeredBy(actor -> Dinero.parsear(
                        SALDO_DE_CUENTA.of(cuenta).resolveFor(actor).waitUntilVisible().getText()));
    }

    private ElSaldo() {
    }
}
