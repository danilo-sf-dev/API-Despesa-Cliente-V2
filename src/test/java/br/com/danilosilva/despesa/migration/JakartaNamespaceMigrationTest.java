package br.com.danilosilva.despesa.migration;

import org.junit.jupiter.api.Test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

class JakartaNamespaceMigrationTest {

    private static final Path MAIN_SOURCE_ROOT = Paths.get("src", "main", "java");

    @Test
    void noJavaxPersistenceOrValidationImportsRemainInMainSource() throws IOException {
        List<String> offendingFiles;
        try (Stream<Path> files = Files.walk(MAIN_SOURCE_ROOT)) {
            offendingFiles = files
                    .filter(p -> p.toString().endsWith(".java"))
                    .filter(this::containsLegacyJavaxImport)
                    .map(Path::toString)
                    .collect(Collectors.toList());
        }
        assertTrue(offendingFiles.isEmpty(),
                "Found javax.persistence/javax.validation imports (must be migrated to jakarta.*): " + offendingFiles);
    }

    private boolean containsLegacyJavaxImport(Path file) {
        try (Stream<String> lines = Files.lines(file)) {
            return lines.anyMatch(line -> line.startsWith("import javax.persistence.")
                    || line.startsWith("import javax.validation."));
        } catch (IOException e) {
            throw new RuntimeException("Failed reading " + file, e);
        }
    }
}
