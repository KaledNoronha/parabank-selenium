package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaRegistro {

    public static final Target NOMBRE = campo("nombre", "customer.firstName");
    public static final Target APELLIDO = campo("apellido", "customer.lastName");
    public static final Target DIRECCION = campo("dirección", "customer.address.street");
    public static final Target CIUDAD = campo("ciudad", "customer.address.city");
    public static final Target ESTADO = campo("estado", "customer.address.state");
    public static final Target CODIGO_POSTAL = campo("código postal", "customer.address.zipCode");
    public static final Target TELEFONO = campo("teléfono", "customer.phoneNumber");
    public static final Target SSN = campo("SSN", "customer.ssn");
    public static final Target USUARIO = campo("usuario", "customer.username");
    public static final Target CLAVE = campo("contraseña", "customer.password");
    public static final Target CONFIRMACION = campo("confirmación de contraseña", "repeatedPassword");

    public static final Target BOTON_REGISTRAR = Target.the("botón Register")
            .locatedBy("//form[@id='customerForm']//input[@value='Register']");

    public static final Target MENSAJE_EXITO = Target.the("mensaje de registro exitoso")
            .locatedBy("//div[@id='rightPanel']/p");

    public static final Target MENSAJE_ERROR = Target.the("mensaje de error del formulario")
            .locatedBy("//span[@class='error']");

    private static Target campo(String nombre, String id) {
        return Target.the("campo " + nombre).located(By.id(id));
    }

    private PaginaRegistro() {
    }
}
