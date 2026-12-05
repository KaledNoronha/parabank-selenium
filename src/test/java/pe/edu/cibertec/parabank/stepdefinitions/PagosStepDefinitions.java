package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.parabank.models.Beneficiario;
import pe.edu.cibertec.parabank.questions.ElMensaje;
import pe.edu.cibertec.parabank.questions.LaConfirmacion;
import pe.edu.cibertec.parabank.tasks.IrAPagoDeServicios;
import pe.edu.cibertec.parabank.tasks.PagarServicio;
import pe.edu.cibertec.parabank.utils.DatosDePrueba;
import pe.edu.cibertec.parabank.utils.Dinero;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static pe.edu.cibertec.parabank.utils.ClavesMemoria.CUENTA_PRINCIPAL;

public class PagosStepDefinitions {

    @When("paga al beneficiario desde su cuenta principal")
    public void pagaAlBeneficiario(Beneficiario beneficiario) {
        Actor actor = theActorInTheSpotlight();
        actor.attemptsTo(
                IrAPagoDeServicios.desdeElMenu(),
                PagarServicio.a(beneficiario, actor.recall(CUENTA_PRINCIPAL))
        );
    }

    @When("intenta pagar al beneficiario con una verificación de cuenta distinta")
    public void intentaPagarConVerificacionDistinta(Beneficiario beneficiario) {
        Actor actor = theActorInTheSpotlight();
        actor.attemptsTo(
                IrAPagoDeServicios.desdeElMenu(),
                PagarServicio.a(beneficiario, actor.recall(CUENTA_PRINCIPAL),
                        DatosDePrueba.cuentaDistintaDe(beneficiario.cuenta()))
        );
    }

    @Then("debería ver que el pago de {string} dólares a {string} desde su cuenta principal fue exitoso")
    public void deberiaVerElPagoExitoso(String monto, String beneficiario) {
        Actor actor = theActorInTheSpotlight();
        String esperado = "Bill Payment to %s in the amount of $%s from account %s was successful."
                .formatted(beneficiario, Dinero.parsear(monto).toPlainString(), actor.recall(CUENTA_PRINCIPAL));
        actor.attemptsTo(Ensure.that(LaConfirmacion.delPago()).isEqualTo(esperado));
    }

    @Then("debería ver el error de validación {string}")
    public void deberiaVerElErrorDeValidacion(String mensaje) {
        theActorInTheSpotlight().attemptsTo(Ensure.that(ElMensaje.deValidacionDelPago(mensaje)).isEqualTo(mensaje));
    }
}