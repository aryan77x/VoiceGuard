
package com.voiceguard;

public class CallRecord {

    private String callId;
    private String customerTranscript;
    private String agentTranscript;

    private boolean consentRequired;
    private boolean consentGiven;

    private boolean escalationRequired;
    private boolean escalationPerformed;

    // Empty constructor for Jackson
    public CallRecord() {
    }

    // Parameterized constructor
    public CallRecord(
            String callId,
            String customerTranscript,
            String agentTranscript,
            boolean consentRequired,
            boolean consentGiven,
            boolean escalationRequired,
            boolean escalationPerformed) {

        this.callId = callId;
        this.customerTranscript = customerTranscript;
        this.agentTranscript = agentTranscript;
        this.consentRequired = consentRequired;
        this.consentGiven = consentGiven;
        this.escalationRequired = escalationRequired;
        this.escalationPerformed = escalationPerformed;
    }

    // Getters

    public String getCallId() {
        return callId;
    }

    public String getCustomerTranscript() {
        return customerTranscript;
    }

    public String getAgentTranscript() {
        return agentTranscript;
    }

    public boolean isConsentRequired() {
        return consentRequired;
    }

    public boolean isConsentGiven() {
        return consentGiven;
    }

    public boolean isEscalationRequired() {
        return escalationRequired;
    }

    public boolean isEscalationPerformed() {
        return escalationPerformed;
    }

    // Setters for Jackson

    public void setCallId(String callId) {
        this.callId = callId;
    }

    public void setCustomerTranscript(String customerTranscript) {
        this.customerTranscript = customerTranscript;
    }

    public void setAgentTranscript(String agentTranscript) {
        this.agentTranscript = agentTranscript;
    }

    public void setConsentRequired(boolean consentRequired) {
        this.consentRequired = consentRequired;
    }

    public void setConsentGiven(boolean consentGiven) {
        this.consentGiven = consentGiven;
    }

    public void setEscalationRequired(boolean escalationRequired) {
        this.escalationRequired = escalationRequired;
    }

    public void setEscalationPerformed(boolean escalationPerformed) {
        this.escalationPerformed = escalationPerformed;
    }
}
