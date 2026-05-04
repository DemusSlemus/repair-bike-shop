package se.kth.nstenquist.repairbikeshop.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import java.time.LocalDateTime;

public class DiagnosticReportTest {

    @Test
    public void testDiagnosticReportDateIsSet() {
        DiagnosticReport report = new DiagnosticReport("broken");
        assertNotNull(report.getDate());
    }

    @Test
    public void testDiagnosticReportCorrectDate() {
        DiagnosticReport report = new DiagnosticReport("broken");
        String result = report.getDate();
        LocalDateTime diagnosticDate = LocalDateTime.now();
        assertTrue(result.contains(Integer.toString(diagnosticDate.getYear())), "Wrong diagnostic year");
        assertTrue(result.contains(Integer.toString(diagnosticDate.getMonthValue())), "Wrong diagnostic month");
        assertTrue(result.contains(Integer.toString(diagnosticDate.getDayOfMonth())), "Wrong diagnostic day");
        assertTrue(result.contains(Integer.toString(diagnosticDate.getHour())), "Wrong diagnostic hour");
        assertTrue(result.contains(Integer.toString(diagnosticDate.getMinute())), "Wrong diagnostic minute");
    }
}