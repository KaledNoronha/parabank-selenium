package pe.edu.cibertec.parabank.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public class PaginaResumenCuentas {

    public static final Target ENLACE_MENU = Target.the("enlace Accounts Overview")
            .locatedBy("//div[@id='leftPanel']//a[normalize-space()='Accounts Overview']");

    // Solo las filas de cuenta tienen enlace; la fila Total no.
    public static final Target ENLACES_DE_CUENTAS = Target.the("números de cuenta del resumen")
            .locatedBy("//table[@id='accountTable']//tbody/tr/td[1]/a");

    public static final Target CUENTA_PRINCIPAL = Target.the("cuenta principal (primera del resumen)")
            .locatedBy("(//table[@id='accountTable']//tbody/tr/td[1]/a)[1]");

    public static final Target SALDO_DE_CUENTA = Target.the("saldo de la cuenta {0}")
            .locatedBy("//table[@id='accountTable']//tbody/tr[td[1]/a[normalize-space()='{0}']]/td[2]");

    private PaginaResumenCuentas() {
    }
}
