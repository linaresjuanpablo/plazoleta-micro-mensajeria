package com.gastropolis.mensajeria.application.handler;

import com.gastropolis.mensajeria.application.dto.request.SendSmsRequestDto;
import com.gastropolis.mensajeria.application.dto.response.SmsResponseDto;

public interface ISmsHandler {

    SmsResponseDto sendSms(SendSmsRequestDto sendSmsRequestDto);
}
