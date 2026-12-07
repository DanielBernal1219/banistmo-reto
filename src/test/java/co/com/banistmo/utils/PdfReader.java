package co.com.banistmo.utils;

import co.com.banistmo.exceptions.PdfDocumentException;
import co.com.banistmo.models.PdfContent;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

public final class PdfReader {

    private static final String PDF_SIGNATURE = "%PDF-";
    private static final int FIRST_PAGE = 1;

    private PdfReader() {
    }

    public static PdfContent read(byte[] file) {
        if (!hasPdfSignature(file)) {
            return PdfContent.notAPdf();
        }
        try (PDDocument pdf = Loader.loadPDF(file)) {
            return new PdfContent(true, pdf.getNumberOfPages(), firstPageText(pdf));
        } catch (IOException e) {
            throw new PdfDocumentException("The file has a PDF signature but cannot be read", e);
        }
    }

    private static boolean hasPdfSignature(byte[] file) {
        return file.length > PDF_SIGNATURE.length()
                && new String(file, 0, PDF_SIGNATURE.length(), StandardCharsets.US_ASCII).equals(PDF_SIGNATURE);
    }

    private static String firstPageText(PDDocument pdf) throws IOException {
        PDFTextStripper stripper = new PDFTextStripper();
        stripper.setStartPage(FIRST_PAGE);
        stripper.setEndPage(FIRST_PAGE);
        return stripper.getText(pdf).replaceAll("\\s+", " ").trim();
    }
}
