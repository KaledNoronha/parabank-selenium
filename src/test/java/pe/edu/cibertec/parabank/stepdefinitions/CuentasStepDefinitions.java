package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.RememberThat;
import net.serenitybdd.screenplay.ensure.Ensure;
import pe.edu.cibertec.parabank.questions.ElSaldo;
import pe.edu.cibertec.parabank.questions.ElTitulo;
import pe.edu.cibertec.parabank.questions.LaConfirmacion;
import pe.edu.cibertec.parabank.questions.LaCuenta;
import pe.edu.cibertec.parabank.tasks.AbrirCuenta;
import pe.edu.cibertec.parabank.tasks.AbrirParaBank;
import pe.edu.cibertec.parabank.tasks.IrAlRegistro;
import pe.edu.cibertec.parabank.tasks.IrAlResumenDeCuentas;
import pe.edu.cibertec.parabank.tasks.RegistrarCliente;
import pe.edu.cibertec.parabank.tasks.TransferirFondos;
import pe.edu.cibertec.parabank.utils.DatosDePrueba;
import pe.edu.cibertec.parabank.utils.Dinero;

import java.math.BigDecimal;

import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static pe.edu.cibertec.parabank.utils.ClavesMemoria.*;

public class CuentasStepDefinitions {

    @Given("que {actor} es un cliente registrado en ParaBank")
    public void esUnClienteRegistrado(Actor actor) {
        actor.wasAbleTo(
                AbrirParaBank.enLaPaginaPrincipal(),
                IrAlRegistro.desdeLaPaginaPrincipal(),
                RegistrarCliente.conDatos(DatosDePrueba.clienteAleatorio()),
                IrAlResumenDeCuentas.desdeElMenu(),
                RememberThat.theValueOf(CUENTA_PRINCIPAL).isAnsweredBy(LaCuenta.principal())
        );
    }

    @When("abre una nueva cuenta de tipo {string}")
    public void abreUnaNuevaCuenta(String tipo) {
        theActorInTheSpotlight().attemptsTo(AbrirCuenta.deTipo(tipo));
    }

    @Then("debería ver el mensaje {string}")
    public void deberiaVerElMensaje(String mensaje) {
        theActorInTheSpotlight().attemptsTo(Ensure.that(ElTitulo.delResultado()).isEqualTo(mensaje));
    }

    @When("transfiere {string} dólares de su cuenta principal a la nueva cuenta")
    public void transfiereDolares(String monto) {
        Actor actor = theActorInTheSpotlight();
        String origen = actor.recall(CUENTA_PRINCIPAL);
        String destino = actor.recall(NUEVA_CUENTA);
        actor.attemptsTo(
                IrAlResumenDeCuentas.desdeElMenu(),
                RememberThat.theValueOf(SALDO_INICIAL).isAnsweredBy(ElSaldo.deLaCuenta(destino)),
                TransferirFondos.de(monto, origen, destino)
        );
    }

    @Then("debería ver que se transfirieron {string} de su cuenta principal a la nueva cuenta")
    public void deberiaVerLaTransferencia(String monto) {
        Actor actor = theActorInTheSpotlight();
        String esperado = "%s has been transferred from account #%s to account #%s."
                .formatted(monto, actor.recall(CUENTA_PRINCIPAL), actor.recall(NUEVA_CUENTA));
        actor.attemptsTo(Ensure.that(LaConfirmacion.deLaTransferencia()).isEqualTo(esperado));
    }

    @Then("el saldo de la nueva cuenta en el resumen de cuentas debería aumentar en {string}")
    public void elSaldoDeberiaAumentar(String aumento) {
        Actor actor = theActorInTheSpotlight();
        BigDecimal saldoInicial = actor.recall(SALDO_INICIAL);
        actor.attemptsTo(
                IrAlResumenDeCuentas.desdeElMenu(),
                Ensure.that(ElSaldo.deLaCuenta(actor.recall(NUEVA_CUENTA)))
                        .isEqualTo(saldoInicial.add(Dinero.parsear(aumento)))
        );
    }
}
