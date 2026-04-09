package com.example.Ex_Handlin_SpringBoot_App.global_exception;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class ExceptionInformation {
    //this class is used to print exception information meaningful
    private String exCode;

    private String exMsgs;

    private LocalDateTime dateTime;

    // Getters and Setters
    public String getExCode() {
        return exCode;
    }

    public void setExCode(String exCode) {
        this.exCode = exCode;
    }

    public String getExMsgs() {
        return exMsgs;
    }

    public void setExMsgs(String exMsgs) {
        this.exMsgs = exMsgs;
    }

    public LocalDateTime getDateTime() {
        return dateTime;
    }

    public void setDateTime(LocalDateTime dateTime) {
        this.dateTime = dateTime;
    }
}
