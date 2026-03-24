package com.gastropolis.mensajeria.application.dto.request;

import jakarta.validation.constraints.NotBlank;

public class SendSmsRequestDto {

    @NotBlank(message = "El número de teléfono es obligatorio")
    private String phoneNumber;

    @NotBlank(message = "El mensaje es obligatorio")
    private String message;

    public SendSmsRequestDto() {
    }

    public SendSmsRequestDto(String phoneNumber, String message) {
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
