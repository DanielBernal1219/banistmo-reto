package co.com.banistmo.tasks;

import co.com.banistmo.interactions.ClosePrivacyNotice;
import co.com.banistmo.userinterfaces.HomePage;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Open;

public class OpenTheSite implements Task {

    @Override
    @Step("{0} opens the Banistmo business home page")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Open.browserOn().the(HomePage.class),
                ClosePrivacyNotice.ifDisplayed()
        );
    }

    public static OpenTheSite banistmoBusiness() {
        return Tasks.instrumented(OpenTheSite.class);
    }
}
