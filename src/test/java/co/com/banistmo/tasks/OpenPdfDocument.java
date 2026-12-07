package co.com.banistmo.tasks;

import co.com.banistmo.interactions.CenterOnScreen;
import co.com.banistmo.interactions.SwitchToNewTab;
import co.com.banistmo.utils.Timeouts;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.actions.Click;
import net.serenitybdd.screenplay.targets.Target;
import net.serenitybdd.screenplay.waits.WaitUntil;

import static co.com.banistmo.userinterfaces.ProductPage.PDF_DOCUMENT_LINK;
import static co.com.banistmo.userinterfaces.ProductPage.TAB;
import static net.serenitybdd.screenplay.matchers.WebElementStateMatchers.isClickable;

public class OpenPdfDocument implements Task {

    private final String document;
    private final String section;

    public OpenPdfDocument(String document, String section) {
        this.document = document;
        this.section = section;
    }

    @Override
    @Step("{0} opens the PDF of the document '#document' from the section '#section'")
    public <T extends Actor> void performAs(T actor) {
        Target sectionTab = TAB.of(section);
        Target pdfLink = PDF_DOCUMENT_LINK.of(document);
        actor.attemptsTo(
                CenterOnScreen.the(sectionTab),
                Click.on(sectionTab),
                WaitUntil.the(pdfLink, isClickable()).forNoMoreThan(Timeouts.element()),
                CenterOnScreen.the(pdfLink),
                Click.on(pdfLink),
                SwitchToNewTab.wherePdfWasOpened()
        );
    }

    public static SectionSelection named(String document) {
        return section -> Tasks.instrumented(OpenPdfDocument.class, document, section);
    }

    @FunctionalInterface
    public interface SectionSelection {
        OpenPdfDocument fromSection(String section);
    }
}
