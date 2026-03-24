package com.gastropolis.mensajeria.application.handler.impl;

import com.gastropolis.mensajeria.application.dto.request.SendSmsRequestDto;
import com.gastropolis.mensajeria.application.dto.response.SmsResponseDto;
import com.gastropolis.mensajeria.application.handler.ISmsHandler;
import com.gastropolis.mensajeria.application.mapper.ISmsRequestMapper;
import com.gastropolis.mensajeria.domain.api.ISmsServicePort;
import com.gastropolis.mensajeria.domain.model.SmsModel;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SmsHandler implements ISmsHandler {

    private final ISmsServicePort smsServicePort;
    private final ISmsRequestMapper smsRequestMapper;

    @Override
    public SmsResponseDto sendSms(SendSmsRequestDto sendSmsRequestDto) {
        SmsModel smsModel = smsRequestMapper.toModel(sendSmsRequestDto);
        smsServicePort.sendSms(smsModel);
        return new SmsResponseDto("SENT", "SMS enviado exitosamente al número " + sendSmsRequestDto.getPhoneNumber());
    }
}
