package com.gastropolis.mensajeria.application.handler.impl;

import com.gastropolis.mensajeria.application.dto.request.SendSmsRequestDto;
import com.gastropolis.mensajeria.application.dto.response.SmsResponseDto;
import com.gastropolis.mensajeria.application.mapper.ISmsRequestMapper;
import com.gastropolis.mensajeria.domain.api.ISmsServicePort;
import com.gastropolis.mensajeria.domain.model.SmsModel;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SmsHandlerTest {

    @Mock
    private ISmsServicePort smsServicePort;

    @Mock
    private ISmsRequestMapper smsRequestMapper;

    @InjectMocks
    private SmsHandler smsHandler;

    // -------------------------------------------------------------------------
    // sendSms – maps request, calls service, builds correct response
    // -------------------------------------------------------------------------

    @Test
    void sendSms_mapsRequestCallsServiceAndReturnsCorrectResponse() {
        String phoneNumber = "+573001234567";
        String message = "Su pedido está listo para recoger";

        SendSmsRequestDto requestDto = new SendSmsRequestDto(phoneNumber, message);
        SmsModel smsModel = new SmsModel(phoneNumber, message);

        when(smsRequestMapper.toModel(requestDto)).thenReturn(smsModel);
        doNothing().when(smsServicePort).sendSms(smsModel);

        SmsResponseDto result = smsHandler.sendSms(requestDto);

        assertNotNull(result);
        assertEquals("SENT", result.getStatus());
        assertEquals("SMS enviado exitosamente al número " + phoneNumber, result.getMessage());

        verify(smsRequestMapper).toModel(requestDto);
        verify(smsServicePort).sendSms(smsModel);
    }

    @Test
    void sendSms_responseMessageContainsPhoneNumber() {
        String phoneNumber = "+571234567890";
        SendSmsRequestDto requestDto = new SendSmsRequestDto(phoneNumber, "Hola");
        SmsModel smsModel = new SmsModel(phoneNumber, "Hola");

        when(smsRequestMapper.toModel(requestDto)).thenReturn(smsModel);

        SmsResponseDto result = smsHandler.sendSms(requestDto);

        assertTrue(result.getMessage().contains(phoneNumber),
                "The response message should contain the phone number");
    }

    @Test
    void sendSms_statusIsAlwaysSent() {
        String phoneNumber = "+570000000000";
        SendSmsRequestDto requestDto = new SendSmsRequestDto(phoneNumber, "Test message");
        SmsModel smsModel = new SmsModel(phoneNumber, "Test message");

        when(smsRequestMapper.toModel(requestDto)).thenReturn(smsModel);

        SmsResponseDto result = smsHandler.sendSms(requestDto);

        assertEquals("SENT", result.getStatus());
    }

    @Test
    void sendSms_invokesSmsServiceExactlyOnce() {
        String phoneNumber = "+573009876543";
        SendSmsRequestDto requestDto = new SendSmsRequestDto(phoneNumber, "Confirmación de pedido");
        SmsModel smsModel = new SmsModel(phoneNumber, "Confirmación de pedido");

        when(smsRequestMapper.toModel(requestDto)).thenReturn(smsModel);

        smsHandler.sendSms(requestDto);

        verify(smsServicePort, times(1)).sendSms(smsModel);
        verifyNoMoreInteractions(smsServicePort);
    }
}
