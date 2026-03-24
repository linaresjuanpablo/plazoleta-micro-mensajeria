package com.gastropolis.mensajeria.domain.usecase;

import com.gastropolis.mensajeria.domain.api.ISmsServicePort;
import com.gastropolis.mensajeria.domain.model.SmsModel;
import com.gastropolis.mensajeria.domain.spi.ISmsClientPort;

public class SmsUseCase implements ISmsServicePort {

    private final ISmsClientPort smsClientPort;

    public SmsUseCase(ISmsClientPort smsClientPort) {
        this.smsClientPort = smsClientPort;
    }

    @Override
    public void sendSms(SmsModel smsModel) {
        smsClientPort.sendSms(smsModel);
    }
}
