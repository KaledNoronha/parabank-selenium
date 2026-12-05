package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaPrincipal {

    public static final Target TITULO_LOGIN = Target.the("título Customer Login")
            .locatedBy("//div[@id='leftPanel']/h2[normalize-space()='Customer Login']");

    public static final Target ENLACE_REGISTRO = Target.the("enlace Register")
            .locatedBy("//div[@id='loginPanel']//a[normalize-space()='Register']");

    public static final Target TITULO = Target.the("título de la página")
            .locatedBy("//div[@id='rightPanel']//h1[@class='title']");

    // En Open Account, Transfer y Bill Pay, el título del formulario y el del resultado conviven en el DOM.
    public static final Target TITULO_RESULTADO = Target.the("título del resultado")
            .locatedBy("//div[@id='openAccountResult' or @id='showResult' or @id='billpayResult']//h1[@class='title']");

    private PaginaPrincipal() {
    }
}
