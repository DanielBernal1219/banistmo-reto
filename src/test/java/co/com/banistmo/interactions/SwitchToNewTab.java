package co.com.banistmo.interactions;

import co.com.banistmo.utils.Timeouts;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Question;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.actions.Switch;
import net.serenitybdd.screenplay.questions.page.TheWebPage;
import net.serenitybdd.screenplay.waits.Wait;

import static co.com.banistmo.utils.ActorMemoryKeys.OPENED_PDF_URL;
import static org.hamcrest.Matchers.containsStringIgnoringCase;
import static org.hamcrest.Matchers.greaterThan;

public class SwitchToNewTab implements Interaction {

    private static final String PDF_EXTENSION = ".pdf";

    @Override
    @Step("{0} switches to the new tab where the PDF was opened")
    public <T extends Actor> void performAs(T actor) {
        actor.attemptsTo(
                Wait.until(numberOfOpenTabs(), greaterThan(1)).forNoMoreThan(Timeouts.newTab()),
                Switch.toNewWindow(),
                Wait.until(TheWebPage.currentUrl(), containsStringIgnoringCase(PDF_EXTENSION))
                        .forNoMoreThan(Timeouts.newTab())
        );
        actor.remember(OPENED_PDF_URL, actor.asksFor(TheWebPage.currentUrl()));
    }

    private static Question<Integer> numberOfOpenTabs() {
        return actor -> BrowseTheWeb.as(actor).getDriver().getWindowHandles().size();
    }

    public static SwitchToNewTab wherePdfWasOpened() {
        return Tasks.instrumented(SwitchToNewTab.class);
    }
}
