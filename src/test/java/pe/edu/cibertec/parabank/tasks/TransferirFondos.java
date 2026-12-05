package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.Enter;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaTransferir.*;

public class TransferirFondos {

    public static Performable de(String monto, String cuentaOrigen, String cuentaDestino) {
        return Task.where("{0} transfiere " + monto + " de la cuenta " + cuentaOrigen + " a la cuenta " + cuentaDestino,
                WaitUntil.the(ENLACE_MENU, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                Click.on(ENLACE_MENU),
                WaitUntil.the(MONTO, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                WaitUntil.the(OPCION_ORIGEN.of(cuentaOrigen), isPresent()).forNoMoreThan(Duration.ofSeconds(15)),
                WaitUntil.the(OPCION_DESTINO.of(cuentaDestino), isPresent()).forNoMoreThan(Duration.ofSeconds(15)),
                Enter.theValue(monto).into(MONTO),
                SelectFromOptions.byValue(cuentaOrigen).from(CUENTA_ORIGEN),
                SelectFromOptions.byValue(cuentaDestino).from(CUENTA_DESTINO),
                Click.on(BOTON_TRANSFERIR),
                WaitUntil.the(CONFIRMACION, isVisible()).forNoMoreThan(Duration.ofSeconds(15))
        );
    }

    private TransferirFondos() {
    }
}
