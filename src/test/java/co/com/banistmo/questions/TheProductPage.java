package co.com.banistmo.questions;

import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Question;

import static co.com.banistmo.userinterfaces.ProductPage.TAB;

public final class TheProductPage {

    private TheProductPage() {
    }

    public static Question<Boolean> showsTheSection(String section) {
        return actor -> TAB.of(section).resolveAllFor(actor).stream()
                .anyMatch(WebElementFacade::isCurrentlyVisible);
    }
}
