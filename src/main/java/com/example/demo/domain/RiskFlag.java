package com.example.demo.domain;

import java.io.Serializable;

public class RiskFlag implements Serializable {

    private String code;
    private int severity;      // 0..10
    private String message;

    public RiskFlag() {}

    public RiskFlag(String code, int severity) {
        this.code = code;
        this.severity = severity;
    }

    public RiskFlag(String code, int severity, String message) {
        this.code = code;
        this.severity = severity;
        this.message = message;
    }

    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }

    public int getSeverity() { return severity; }
    public void setSeverity(int severity) { this.severity = severity; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
