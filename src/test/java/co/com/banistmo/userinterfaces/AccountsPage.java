package co.com.banistmo.userinterfaces;

import net.serenitybdd.screenplay.targets.Target;

public final class AccountsPage {

    public static final Target LEARN_MORE_BUTTON_OF_PRODUCT = Target.the("learn more button of {0}")
            .locatedBy("//div[@data-testid='ml-card'][.//h3[normalize-space()='{0}']]"
                    + "//button[@data-testid='ml-card-actions-button']");

    private AccountsPage() {
    }
}
