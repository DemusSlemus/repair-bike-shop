package se.kth.nstenquist.repairbikeshop.model;

import java.time.LocalDateTime;

/**
 * Represents the diagnostic report made by the technician. 
 */
public class DiagnosticReport {
    private String description;
    private String date;

    /**
     * Creates a new instance.
     * 
     * @param diagnosticReportDescr The diagnostic description from
     *                              the technician.
     */
    public DiagnosticReport(String diagnosticReportDescr) {
        this.description = diagnosticReportDescr;
        this.date = LocalDateTime.now().toString();
    }

    /** 
     * Get the value of <code>description<code>
     * 
     * @return the value of <code>description<code>
     */
    public String getDescription() {
        return description;
    }

    /** 
     * Get the value of <code>date<code>
     * 
     * @return the value of <code>date<code>
     */
    public String getDate() {
        return date;
    }
}
