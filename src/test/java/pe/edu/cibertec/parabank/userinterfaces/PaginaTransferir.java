package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaTransferir {

    public static final Target ENLACE_MENU = Target.the("enlace Transfer Funds")
            .locatedBy("//div[@id='leftPanel']//a[normalize-space()='Transfer Funds']");

    // El resultado reutiliza los ids amount/fromAccountId/toAccountId: se acotan al formulario.
    public static final Target MONTO = Target.the("monto a transferir")
            .locatedBy("//form[@id='transferForm']//input[@id='amount']");

    public static final Target CUENTA_ORIGEN = Target.the("cuenta de origen")
            .locatedBy("//form[@id='transferForm']//select[@id='fromAccountId']");

    public static final Target CUENTA_DESTINO = Target.the("cuenta de destino")
            .locatedBy("//form[@id='transferForm']//select[@id='toAccountId']");

    public static final Target OPCION_ORIGEN = Target.the("opción de origen {0}")
            .locatedBy("//form[@id='transferForm']//select[@id='fromAccountId']/option[@value='{0}']");

    public static final Target OPCION_DESTINO = Target.the("opción de destino {0}")
            .locatedBy("//form[@id='transferForm']//select[@id='toAccountId']/option[@value='{0}']");

    public static final Target BOTON_TRANSFERIR = Target.the("botón Transfer")
            .locatedBy("//form[@id='transferForm']//input[@value='Transfer']");

    public static final Target CONFIRMACION = Target.the("texto de confirmación de la transferencia")
            .locatedBy("//div[@id='showResult']/p");

    private PaginaTransferir() {
    }
}
