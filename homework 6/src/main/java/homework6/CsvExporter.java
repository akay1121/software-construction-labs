package homework6;

public class CsvExporter implements ReportExporter {
    @Override
    public void export(String reportText, String path) {
        int lines = reportText == null ? 0 : reportText.split("\n").length;
        System.out.println("CSV -> " + path + ": " + lines + " lines");
    }
}
