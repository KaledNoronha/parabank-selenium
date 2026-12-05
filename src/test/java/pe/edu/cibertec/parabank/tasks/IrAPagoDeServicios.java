package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagarServicios.ENLACE_MENU;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaPagarServicios.NOMBRE;

public class IrAPagoDeServicios {

    public static Performable desdeElMenu() {
        return Task.where("{0} abre Bill Pay",
                WaitUntil.the(ENLACE_MENU, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                Click.on(ENLACE_MENU),
                WaitUntil.the(NOMBRE, isVisible()).forNoMoreThan(Duration.ofSeconds(15))
        );
    }

    private IrAPagoDeServicios() {
    }
}