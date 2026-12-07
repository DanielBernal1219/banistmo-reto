package co.com.banistmo.exceptions;

public class PdfDocumentException extends RuntimeException {

    public PdfDocumentException(String message) {
        super(message);
    }

    public PdfDocumentException(String message, Throwable cause) {
        super(message, cause);
    }
}
