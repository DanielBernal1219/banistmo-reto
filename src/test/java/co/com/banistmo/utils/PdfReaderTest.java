package co.com.banistmo.utils;

import co.com.banistmo.models.PdfContent;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.containsString;
import static org.hamcrest.Matchers.emptyString;
import static org.hamcrest.Matchers.is;

class PdfReaderTest {

    private static final String TITLE = "Contrato unico de Productos y Servicios Bancarios";

    @Test
    void readsPagesAndFirstPageTextOfARealPdf() throws IOException {
        PdfContent content = PdfReader.read(pdfWithPages(TITLE, "Second page"));

        assertThat(content.hasPdfSignature(), is(true));
        assertThat(content.numberOfPages(), is(2));
        assertThat(content.firstPageText(), containsString(TITLE));
    }

    @Test
    void firstPageTextDoesNotIncludeOtherPages() throws IOException {
        PdfContent content = PdfReader.read(pdfWithPages("Cover", "Clause 1"));

        assertThat(content.firstPageText().contains("Clause 1"), is(false));
    }

    @Test
    void rejectsAnHtmlPageRenamedAsPdf() {
        PdfContent content = PdfReader.read("<html>Not found</html>".getBytes(StandardCharsets.UTF_8));

        assertThat(content.hasPdfSignature(), is(false));
        assertThat(content.numberOfPages(), is(0));
        assertThat(content.firstPageText(), is(emptyString()));
    }

    @Test
    void rejectsAnEmptyFile() {
        PdfContent content = PdfReader.read(new byte[0]);

        assertThat(content.hasPdfSignature(), is(false));
    }

    private static byte[] pdfWithPages(String... pageTexts) throws IOException {
        try (PDDocument pdf = new PDDocument(); ByteArrayOutputStream output = new ByteArrayOutputStream()) {
            PDType1Font font = new PDType1Font(Standard14Fonts.FontName.HELVETICA);
            for (String text : pageTexts) {
                PDPage page = new PDPage();
                pdf.addPage(page);
                try (PDPageContentStream stream = new PDPageContentStream(pdf, page)) {
                    stream.beginText();
                    stream.setFont(font, 12);
                    stream.newLineAtOffset(50, 700);
                    stream.showText(text);
                    stream.endText();
                }
            }
            pdf.save(output);
            return output.toByteArray();
        }
    }
}
