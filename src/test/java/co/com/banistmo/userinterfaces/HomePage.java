package co.com.banistmo.userinterfaces;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.screenplay.targets.Target;

public class HomePage extends PageObject {

    public static final Target PRIVACY_NOTICE_ACCEPT_BUTTON = Target.the("privacy notice accept button")
            .locatedBy("//button[normalize-space()='Entendido']");

    public static final Target MAIN_MENU_OPTION = Target.the("main menu option {0}")
            .locatedBy("//button[@aria-label='Abrir menú de navegación'][normalize-space()='{0}']");

    public static final Target SUB_MENU_OPTION = Target.the("sub menu option {0}")
            .locatedBy("//a[normalize-space()='{0}'][contains(@href,'/empresas/')]");
}
