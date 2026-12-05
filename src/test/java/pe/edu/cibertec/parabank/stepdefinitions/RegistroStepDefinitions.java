package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.questions.ElMensaje;
import pe.edu.cibertec.parabank.questions.ElTitulo;
import pe.edu.cibertec.parabank.tasks.RegistrarCliente;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;

public class RegistroStepDefinitions {

    @When("registra sus datos en el formulario")
    public void registraSusDatos(Cliente cliente) {
        theActorInTheSpotlight().attemptsTo(RegistrarCliente.conDatos(cliente));
    }

    @Then("ve el título de bienvenida con su usuario")
    public void veElTituloDeBienvenida() {
        Actor actor = theActorInTheSpotlight();
        actor.attemptsTo(
                Ensure.that(ElTitulo.deLaPagina()).isEqualTo("Welcome " + actor.recall(ClavesMemoria.USUARIO))
        );
    }

    @Then("ve el mensaje de éxito {string}")
    public void veElMensajeDeExito(String mensaje) {
        theActorInTheSpotlight().attemptsTo(Ensure.that(ElMensaje.deExito()).isEqualTo(mensaje));
    }

    @Then("ve el mensaje de error {string}")
    public void veElMensajeDeError(String mensaje) {
        theActorInTheSpotlight().attemptsTo(Ensure.that(ElMensaje.deError()).isEqualTo(mensaje));
    }
}
