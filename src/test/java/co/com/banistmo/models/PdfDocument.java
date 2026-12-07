package co.com.banistmo.models;

import java.nio.file.Path;

public record PdfDocument(String url, int statusCode, String contentType, PdfContent content, Path evidence) {
}
