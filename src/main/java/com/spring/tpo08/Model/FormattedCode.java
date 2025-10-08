package com.spring.tpo08.Model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class FormattedCode implements Serializable {
    private String id;
    private String originalCode;
    private String formattedCode;
    private LocalDateTime creationTime;
    private long durationSeconds;

    public FormattedCode() {
        this.creationTime = LocalDateTime.now();
    }

    public FormattedCode(String id, String originalCode, String formattedCode, long durationSeconds) {
        this.id = id;
        this.originalCode = originalCode;
        this.formattedCode = formattedCode;
        this.creationTime = LocalDateTime.now();
        this.durationSeconds = durationSeconds;
    }

    public boolean isExpired() {
        return creationTime.plusSeconds(durationSeconds).isBefore(LocalDateTime.now());
    }


    public String getId() { return id; }
    public String getOriginalCode() { return originalCode; }
    public String getFormattedCode() { return formattedCode; }
    public LocalDateTime getCreationTime() { return creationTime; }
    public long getDurationSeconds() { return durationSeconds; }

    public void setId(String id) { this.id = id; }
    public void setOriginalCode(String originalCode) { this.originalCode = originalCode; }
    public void setFormattedCode(String formattedCode) { this.formattedCode = formattedCode; }
    public void setCreationTime(LocalDateTime creationTime) { this.creationTime = creationTime; }
    public void setDurationSeconds(long durationSeconds) { this.durationSeconds = durationSeconds; }
}
