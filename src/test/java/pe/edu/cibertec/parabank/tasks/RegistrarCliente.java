package pe.edu.cibertec.parabank.tasks;

import net.serenitybdd.screenplay.Performable;
import net.serenitybdd.screenplay.RememberThat;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.waits.WaitUntil;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.utils.ClavesMemoria;

import java.time.Duration;

import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;
import static pe.edu.cibertec.parabank.interactions.EscribirSiHayValor.en;
import static pe.edu.cibertec.parabank.userinterfaces.PaginaRegistro.*;

public class RegistrarCliente {

    public static Performable conDatos(Cliente cliente) {
        return Task.where("{0} registra al cliente " + cliente.usuario(),
                WaitUntil.the(NOMBRE, isVisible()).forNoMoreThan(Duration.ofSeconds(15)),
                en(NOMBRE, cliente.nombre()),
                en(APELLIDO, cliente.apellido()),
                en(DIRECCION, cliente.direccion()),
                en(CIUDAD, cliente.ciudad()),
                en(ESTADO, cliente.estado()),
                en(CODIGO_POSTAL, cliente.codigoPostal()),
                en(TELEFONO, cliente.telefono()),
                en(SSN, cliente.ssn()),
                en(USUARIO, cliente.usuario()),
                en(CLAVE, cliente.clave()),
                en(CONFIRMACION, cliente.confirmacion()),
                Click.on(BOTON_REGISTRAR),
                RememberThat.theValueOf(ClavesMemoria.USUARIO).is(cliente.usuario())
        );
    }

    private RegistrarCliente() {
    }
}
