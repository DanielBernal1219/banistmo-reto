package co.com.banistmo.interactions;

import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.abilities.BrowseTheWeb;
import net.serenitybdd.screenplay.targets.Target;

public class CenterOnScreen implements Interaction {

    private static final String SCROLL_TO_CENTER = "arguments[0].scrollIntoView({block: 'center', inline: 'center'});";

    private final Target element;

    public CenterOnScreen(Target element) {
        this.element = element;
    }

    @Override
    @Step("{0} centers #element on the screen")
    public <T extends Actor> void performAs(T actor) {
        BrowseTheWeb.as(actor).evaluateJavascript(SCROLL_TO_CENTER, element.resolveFor(actor));
    }

    public static CenterOnScreen the(Target element) {
        return Tasks.instrumented(CenterOnScreen.class, element);
    }
}
