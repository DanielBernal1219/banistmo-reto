package co.com.banistmo.tasks;

import co.com.banistmo.interactions.CenterOnScreen;
import co.com.banistmo.utils.Timeouts;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.com.banistmo.userinterfaces.AccountsPage.LEARN_MORE_BUTTON_OF_PRODUCT;
import static co.com.banistmo.userinterfaces.ProductPage.CONTACT_SECTION;
import static co.com.banistmo.userinterfaces.ProductPage.PRODUCT_TITLE;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isPresent;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isVisible;

public class EnterProduct implements Task {

    private final String product;

    public EnterProduct(String product) {
        this.product = product;
    }

    @Override
    @Step("{0} enters the product '#product'")
    public <T extends Actor> void performAs(T actor) {
        Target learnMoreButton = LEARN_MORE_BUTTON_OF_PRODUCT.of(product);
        actor.attemptsTo(
                WaitUntil.the(learnMoreButton, isClickable()).forNoMoreThan(Timeouts.element()),
                CenterOnScreen.the(learnMoreButton),
                Click.on(learnMoreButton),
                WaitUntil.the(PRODUCT_TITLE.of(product), isVisible()).forNoMoreThan(Timeouts.element()),
                WaitUntil.the(CONTACT_SECTION, isPresent()).forNoMoreThan(Timeouts.element())
        );
    }

    public static EnterProduct named(String product) {
        return Tasks.instrumented(EnterProduct.class, product);
    }
}
