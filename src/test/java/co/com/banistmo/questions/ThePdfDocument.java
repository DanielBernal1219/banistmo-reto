package co.com.banistmo.questions;

import co.com.banistmo.exceptions.PdfDocumentException;
import co.com.banistmo.models.PdfDocument;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.Question;

import java.net.URI;

import static co.com.banistmo.utils.ActorMemoryKeys.DOWNLOADED_PDF;

public final class ThePdfDocument {

    private static final String PDF_EXTENSION = ".pdf";

    private ThePdfDocument() {
    }

    public static Question<Boolean> urlEndsWithPdf() {
        return actor -> URI.create(downloadedBy(actor).url()).getPath().toLowerCase().endsWith(PDF_EXTENSION);
    }

    public static Question<Integer> downloadStatusCode() {
        return actor -> downloadedBy(actor).statusCode();
    }

    public static Question<String> contentType() {
        return actor -> downloadedBy(actor).contentType();
    }

    public static Question<Boolean> hasPdfSignature() {
        return actor -> downloadedBy(actor).content().hasPdfSignature();
    }

    public static Question<Integer> numberOfPages() {
        return actor -> downloadedBy(actor).content().numberOfPages();
    }

    public static Question<String> firstPageText() {
        return actor -> downloadedBy(actor).content().firstPageText();
    }

    private static PdfDocument downloadedBy(Actor actor) {
        PdfDocument document = actor.recall(DOWNLOADED_PDF);
        if (document == null) {
            throw new PdfDocumentException("The actor has not downloaded any PDF yet");
        }
        return document;
    }
}
