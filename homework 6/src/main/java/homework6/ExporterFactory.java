package homework6;

public class ExporterFactory {
    public static ReportExporter create(String format) {
        if (format == null) {
            throw new IllegalArgumentException("unknown format: null");
        }
        switch (format.toLowerCase()) {
            case "csv":
                return new CsvExporter();
            case "pdf":
                return new PdfExporter();
            case "txt":
                return new TxtExporter();
            default:
                throw new IllegalArgumentException("unknown format: " + format);
        }
    }
}
