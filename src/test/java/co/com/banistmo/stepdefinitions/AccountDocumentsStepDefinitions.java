package co.com.banistmo.stepdefinitions;

import co.com.banistmo.questions.ThePdfDocument;
import co.com.banistmo.questions.TheProductPage;
import co.com.banistmo.tasks.DownloadOpenedPdf;
import co.com.banistmo.tasks.EnterProduct;
import co.com.banistmo.tasks.OpenPdfDocument;
import co.com.banistmo.tasks.OpenTheSite;
import co.com.banistmo.tasks.SelectFromMenu;
import co.com.banistmo.utils.ProjectConfiguration;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;

import static net.serenitybdd.screenplay.GivenWhenThen.seeThat;
import static net.serenitybdd.screenplay.actors.OnStage.theActorCalled;
import static net.serenitybdd.screenplay.actors.OnStage.theActorInTheSpotlight;
import static org.hamcrest.Matchers.containsStringIgnoringCase;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;
import static org.hamcrest.Matchers.is;

public class AccountDocumentsStepDefinitions {

    private static final String ACTOR_NAME = "Business client";
    private static final String DOCUMENTS_BASE_URL = "documents.base.url";
    private static final int HTTP_OK = 200;
    private static final String PDF_CONTENT_TYPE = "application/pdf";

    @Dado("que el cliente está en la página de Banistmo Empresas")
    public void theClientIsOnTheBusinessHomePage() {
        theActorCalled(ACTOR_NAME)
                .whoCan(CallAnApi.at(ProjectConfiguration.property(DOCUMENTS_BASE_URL)))
                .wasAbleTo(OpenTheSite.banistmoBusiness());
    }

    @Cuando("ingresa al menú {string}")
    public void entersTheMainMenu(String mainOption) {
        theActorInTheSpotlight().attemptsTo(SelectFromMenu.mainOption(mainOption));
    }

    @Y("selecciona la opción {string}")
    public void selectsTheSubOption(String subOption) {
        theActorInTheSpotlight().attemptsTo(SelectFromMenu.subOption(subOption));
    }

    @Y("ingresa a la opción {string}")
    public void entersTheProduct(String product) {
        theActorInTheSpotlight().attemptsTo(EnterProduct.named(product));
    }

    @Y("abre el PDF del documento {string} en la sección {string}")
    public void opensThePdfDocument(String document, String section) {
        theActorInTheSpotlight().attemptsTo(
                OpenPdfDocument.named(document).fromSection(section),
                DownloadOpenedPdf.forInspection()
        );
    }

    @Entonces("el documento abierto es un archivo PDF válido")
    public void theOpenedDocumentIsAValidPdf() {
        theActorInTheSpotlight().should(
                seeThat("the document URL ends with .pdf", ThePdfDocument.urlEndsWithPdf(), is(true)),
                seeThat("the download status code", ThePdfDocument.downloadStatusCode(), equalTo(HTTP_OK)),
                seeThat("the server content type", ThePdfDocument.contentType(), equalTo(PDF_CONTENT_TYPE)),
                seeThat("the file starts with the %PDF signature", ThePdfDocument.hasPdfSignature(), is(true)),
                seeThat("the number of pages", ThePdfDocument.numberOfPages(), greaterThan(0))
        );
    }

    @Entonces("no debe ver la sección {string}")
    public void doesNotSeeTheSection(String section) {
        theActorInTheSpotlight().should(
                seeThat("the section " + section + " is displayed", TheProductPage.showsTheSection(section), is(false))
        );
    }

    @Y("el documento corresponde al {string}")
    public void theDocumentMatches(String expectedTitle) {
        theActorInTheSpotlight().should(
                seeThat("the first page text", ThePdfDocument.firstPageText(),
                        containsStringIgnoringCase(expectedTitle))
        );
    }
}
