package co.com.banistmo.models;

public record PdfContent(boolean hasPdfSignature, int numberOfPages, String firstPageText) {

    public static PdfContent notAPdf() {
        return new PdfContent(false, 0, "");
    }
}
