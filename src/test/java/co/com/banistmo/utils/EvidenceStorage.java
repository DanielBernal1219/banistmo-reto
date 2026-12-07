package co.com.banistmo.utils;

import co.com.banistmo.exceptions.PdfDocumentException;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class EvidenceStorage {

    private static final Path EVIDENCE_FOLDER = Path.of("build", "evidence");

    private EvidenceStorage() {
    }

    public static Path save(String fileName, byte[] content) {
        try {
            Files.createDirectories(EVIDENCE_FOLDER);
            return Files.write(EVIDENCE_FOLDER.resolve(fileName), content);
        } catch (IOException e) {
            throw new PdfDocumentException("Could not save the evidence file " + fileName, e);
        }
    }
}
