package pe.edu.cibertec.parabank.stepdefinitions;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.DataTableType;
import io.cucumber.java.ParameterType;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import pe.edu.cibertec.parabank.models.Cliente;
import pe.edu.cibertec.parabank.utils.DatosDePrueba;

import java.util.HashMap;
import java.util.Map;

import static java.util.Objects.requireNonNullElseGet;

public class ParameterDefinitions {

    @ParameterType(".*")
    public Actor actor(String nombre) {
        return OnStage.theActorCalled(nombre);
    }

    @DataTableType
    public Cliente cliente(DataTable tabla) {
        Map<String, String> campos = new HashMap<>();
        tabla.cells().forEach(fila -> campos.put(fila.get(0), fila.get(1)));
        return new Cliente(campos.get("nombre"), campos.get("apellido"), campos.get("direccion"),
                campos.get("ciudad"), campos.get("estado"), campos.get("codigoPostal"),
                campos.get("telefono"), campos.get("ssn"),
                requireNonNullElseGet(campos.get("usuario"), DatosDePrueba::usuarioAleatorio),
                campos.get("clave"), campos.get("confirmacion"));
    }
}
