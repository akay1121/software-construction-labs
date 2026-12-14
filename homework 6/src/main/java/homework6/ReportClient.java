package homework6;

public class ReportClient {
    public static void main(String[] args) {
        String format = "csv";
        String reportText = "alpha\nbeta\ngamma";
        try {
            ReportExporter exporter = ExporterFactory.create(format);
            exporter.export(reportText, "report.txt");
        } catch (IllegalArgumentException e) {
            System.out.println("Export skipped: " + e.getMessage());
        }
    }
}
