package com.gastropolis.mensajeria.domain.model;

public class SmsModel {

    private String phoneNumber;
    private String message;

    public SmsModel() {
    }

    public SmsModel(String phoneNumber, String message) {
        this.phoneNumber = phoneNumber;
        this.message = message;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }
}
