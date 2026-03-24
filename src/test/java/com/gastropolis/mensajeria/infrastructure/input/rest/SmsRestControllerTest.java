package com.gastropolis.mensajeria.infrastructure.input.rest;

import com.gastropolis.mensajeria.application.dto.request.SendSmsRequestDto;
import com.gastropolis.mensajeria.application.dto.response.SmsResponseDto;
import com.gastropolis.mensajeria.application.handler.ISmsHandler;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SmsRestControllerTest {

    @Mock
    private ISmsHandler smsHandler;

    @InjectMocks
    private SmsRestController smsRestController;

    @Test
    void sendSms_returnsOkWithResponse() {
        SendSmsRequestDto request = new SendSmsRequestDto("+573001234567", "PIN: 1234");
        SmsResponseDto expected = new SmsResponseDto("SUCCESS", "SMS enviado exitosamente");
        when(smsHandler.sendSms(request)).thenReturn(expected);

        ResponseEntity<SmsResponseDto> result = smsRestController.sendSms(request);

        assertEquals(HttpStatus.OK, result.getStatusCode());
        assertEquals(expected, result.getBody());
        verify(smsHandler).sendSms(request);
    }

    @Test
    void sendSms_delegatesToHandler() {
        SendSmsRequestDto request = new SendSmsRequestDto("+573009876543", "Tu pedido está listo");
        SmsResponseDto response = new SmsResponseDto("SUCCESS", "Mensaje enviado");
        when(smsHandler.sendSms(request)).thenReturn(response);

        smsRestController.sendSms(request);

        verify(smsHandler, times(1)).sendSms(request);
    }
}
