package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaAbrirCuenta {

    public static final Target ENLACE_MENU = Target.the("enlace Open New Account")
            .locatedBy("//div[@id='leftPanel']//a[normalize-space()='Open New Account']");

    public static final Target TIPO = Target.the("tipo de cuenta")
            .locatedBy("//div[@id='openAccountForm']//select[@id='type']");

    public static final Target OPCIONES_CUENTA_ORIGEN = Target.the("opciones de cuenta de origen")
            .locatedBy("//div[@id='openAccountForm']//select[@id='fromAccountId']/option");

    public static final Target BOTON_ABRIR = Target.the("botón Open New Account")
            .locatedBy("//div[@id='openAccountForm']//input[@value='Open New Account']");

    public static final Target NUEVA_CUENTA = Target.the("número de la nueva cuenta")
            .locatedBy("//div[@id='openAccountResult']//a[@id='newAccountId']");

    private PaginaAbrirCuenta() {
    }
}
