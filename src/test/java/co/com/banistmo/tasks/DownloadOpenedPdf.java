package co.com.banistmo.tasks;

import co.com.banistmo.exceptions.PdfDocumentException;
import co.com.banistmo.models.PdfContent;
import co.com.banistmo.models.PdfDocument;
import co.com.banistmo.utils.EvidenceStorage;
import co.com.banistmo.utils.PdfReader;
import io.restassured.response.Response;
import net.serenitybdd.annotations.Step;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Task;
import net.serenitybdd.screenplay.Tasks;
import net.serenitybdd.screenplay.rest.interactions.Get;

import java.net.URI;
import java.nio.file.Path;

import static co.com.banistmo.utils.ActorMemoryKeys.DOWNLOADED_PDF;
import static co.com.banistmo.utils.ActorMemoryKeys.OPENED_PDF_URL;

public class DownloadOpenedPdf implements Task {

    private static final String USER_AGENT = "Mozilla/5.0";

    @Override
    @Step("{0} downloads the opened PDF to inspect its content")
    public <T extends Actor> void performAs(T actor) {
        String url = openedPdfUrl(actor);
        actor.attemptsTo(
                Get.resource(URI.create(url).getRawPath())
                        .with(request -> request.urlEncodingEnabled(false).header("User-Agent", USER_AGENT))
        );

        Response response = SerenityRest.lastResponse();
        byte[] file = response.asByteArray();
        PdfContent content = PdfReader.read(file);
        Path evidence = EvidenceStorage.save(fileNameOf(url), file);

        actor.remember(DOWNLOADED_PDF,
                new PdfDocument(url, response.statusCode(), contentTypeOf(response), content, evidence));
    }

    private static String openedPdfUrl(Actor actor) {
        String url = actor.recall(OPENED_PDF_URL);
        if (url == null) {
            throw new PdfDocumentException("No PDF has been opened before downloading it");
        }
        return url;
    }

    private static String contentTypeOf(Response response) {
        return response.contentType().split(";")[0].trim().toLowerCase();
    }

    private static String fileNameOf(String url) {
        return Path.of(URI.create(url).getPath()).getFileName().toString();
    }

    public static DownloadOpenedPdf forInspection() {
        return Tasks.instrumented(DownloadOpenedPdf.class);
    }
}
