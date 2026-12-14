package homework6;

public class TxtExporter implements ReportExporter {
    @Override
    public void export(String reportText, String path) {
        int lines = reportText == null ? 0 : reportText.split("\n").length;
        System.out.println("TXT -> " + path + ": " + lines + " lines");
    }
}
