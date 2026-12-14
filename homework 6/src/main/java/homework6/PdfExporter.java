package homework6;

public class PdfExporter implements ReportExporter {
    @Override
    public void export(String reportText, String path) {
        int lines = reportText == null ? 0 : reportText.split("\n").length;
        System.out.println("PDF -> " + path + ": " + lines + " lines");
    }
}
