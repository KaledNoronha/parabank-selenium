package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.RememberThat;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.actions.SelectFromOptions;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.questions.LaCuenta;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaAbrirCuenta.*;

public class AbrirCuenta {

    public static Performable deTipo(String tipo) {
        return Task.where("{0} abre una nueva cuenta de tipo " + tipo,
                WaitUntil.the(ENLACE_MENU, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                Click.on(ENLACE_MENU),
                WaitUntil.the(TIPO, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                WaitUntil.the(OPCIONES_CUENTA_ORIGEN, isPresent()).forNoMoreThan(Duration.ofSeconds(15)),
                SelectFromOptions.byVisibleText(tipo).from(TIPO),
                Click.on(BOTON_ABRIR),
                WaitUntil.the(NUEVA_CUENTA, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                RememberThat.theValueOf(ClavesMemoria.NUEVA_CUENTA).isAnsweredBy(LaCuenta.nueva())
        );
    }

    private AbrirCuenta() {
    }
}
