package co.com.banistmo.interactions;

import co.com.banistmo.utils.Timeouts;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.core.pages.WebElementFacade;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Interaction;
import net.serenitybdd.screenplay.Tasks;
import org.openqa.selenium.TimeoutException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static co.com.banistmo.userinterfaces.HomePage.PRIVACY_NOTICE_ACCEPT_BUTTON;

public class ClosePrivacyNotice implements Interaction {

    private static final Logger LOGGER = LoggerFactory.getLogger(ClosePrivacyNotice.class);

    @Override
    @Step("{0} closes the privacy notice if it is displayed")
    public <T extends Actor> void performAs(T actor) {
        WebElementFacade acceptButton = PRIVACY_NOTICE_ACCEPT_BUTTON.resolveFor(actor);
        try {
            acceptButton.withTimeoutOf(Timeouts.privacyNotice()).waitUntilClickable().click();
            acceptButton.withTimeoutOf(Timeouts.privacyNotice()).waitUntilNotVisible();
        } catch (TimeoutException noticeNotDisplayed) {
            LOGGER.debug("Privacy notice was not displayed within {}", Timeouts.privacyNotice());
        }
    }

    public static ClosePrivacyNotice ifDisplayed() {
        return Tasks.instrumented(ClosePrivacyNotice.class);
    }
}
