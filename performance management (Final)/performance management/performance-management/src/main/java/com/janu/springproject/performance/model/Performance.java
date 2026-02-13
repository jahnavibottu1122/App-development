package com.janu.springproject.performance.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import java.time.LocalDateTime;

@Entity
public class Performance {
    @Id
    @Digits(integer = 8, fraction = 0, message = "ID must be a maximum of 8 digits")
    private int id;

    @NotBlank(message = "Report type must not be blank")
    private String reportType;

    @NotBlank(message = "Data must not be blank")
    private String data;

    @PastOrPresent(message = "Date must be in the past or present")
    private LocalDateTime generatedOn;

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getReportType() {
        return reportType;
    }

    public void setReportType(String reportType) {
        this.reportType = reportType;
    }

    public String getData() {
        return data;
    }

    public void setData(String data) {
        this.data = data;
    }

    public LocalDateTime getGeneratedOn() {
        return generatedOn;
    }

    public void setGeneratedOn(LocalDateTime generatedOn) {
        this.generatedOn = generatedOn;
    }
}