
package com.voiceguard;

public class Violation {

    private String violationId;
    private String callId;
    private String category;
    private String severity;
    private String evidence;

    // Constructor
    public Violation(String violationId, String callId,
                     String category, String severity,
                     String evidence) {

        this.violationId = violationId;
        this.callId = callId;
        this.category = category;
        this.severity = severity;
        this.evidence = evidence;
    }

    // Getter methods
    public String getViolationId() {
        return violationId;
    }

    public String getCallId() {
        return callId;
    }

    public String getCategory() {
        return category;
    }

    public String getSeverity() {
        return severity;
    }

    public String getEvidence() {
        return evidence;
    }

    // Display violation details
    public void displayViolation() {

        System.out.println("Violation ID : " + violationId);
        System.out.println("Call ID      : " + callId);
        System.out.println("Category     : " + category);
        System.out.println("Severity     : " + severity);
        System.out.println("Evidence     : " + evidence);
    }
}
