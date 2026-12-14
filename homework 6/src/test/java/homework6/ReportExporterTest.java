package homework6;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertThrows;

class ReportExporterTest {

    @Test
    void returnsMatchingExporters() {
        assertTrue(ExporterFactory.create("csv") instanceof CsvExporter);
        assertTrue(ExporterFactory.create("pdf") instanceof PdfExporter);
        assertTrue(ExporterFactory.create("txt") instanceof TxtExporter);
    }

    @Test
    void unknownFormatThrows() {
        assertThrows(IllegalArgumentException.class, () -> ExporterFactory.create("json"));
        assertThrows(IllegalArgumentException.class, () -> ExporterFactory.create(null));
    }
}
