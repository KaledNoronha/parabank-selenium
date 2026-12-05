package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;
import org.openqa.selenium.By;

public class PaginaPagarServicios {

    public static final Target ENLACE_MENU = Target.the("enlace Bill Pay")
            .locatedBy("//div[@id='leftPanel']//a[normalize-space()='Bill Pay']");

    // Los ids del formulario son dinámicos: se localiza por name.
    public static final Target NOMBRE = campo("nombre del beneficiario", "payee.name");
    public static final Target DIRECCION = campo("dirección", "payee.address.street");
    public static final Target CIUDAD = campo("ciudad", "payee.address.city");
    public static final Target ESTADO = campo("estado", "payee.address.state");
    public static final Target CODIGO_POSTAL = campo("código postal", "payee.address.zipCode");
    public static final Target TELEFONO = campo("teléfono", "payee.phoneNumber");
    public static final Target CUENTA = campo("número de cuenta", "payee.accountNumber");
    public static final Target VERIFICAR_CUENTA = campo("verificación de cuenta", "verifyAccount");
    public static final Target MONTO = campo("monto", "amount");

    public static final Target CUENTA_ORIGEN = Target.the("cuenta de origen")
            .located(By.name("fromAccountId"));

    public static final Target OPCION_ORIGEN = Target.the("opción de origen {0}")
            .locatedBy("//select[@name='fromAccountId']/option[@value='{0}']");

    public static final Target BOTON_ENVIAR = Target.the("botón Send Payment")
            .locatedBy("//input[@value='Send Payment']");

    // El resultado reutiliza ids como amount/fromAccountId: se acota al contenedor del resultado.
    public static final Target CONFIRMACION = Target.the("texto de confirmación del pago")
            .locatedBy("//div[@id='billpayResult']/p[1]");

    // Los span.error de cada campo existen siempre en el DOM; se localiza el que tiene el texto esperado.
    public static final Target ERROR_DE_VALIDACION = Target.the("error de validación '{0}'")
            .locatedBy("//span[contains(@class,'error')][normalize-space()='{0}']");

    private static Target campo(String nombre, String name) {
        return Target.the("campo " + nombre).located(By.name(name));
    }

    private PaginaPagarServicios() {
    }
}