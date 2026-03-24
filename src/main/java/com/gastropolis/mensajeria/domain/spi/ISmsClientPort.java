package com.gastropolis.mensajeria.domain.spi;

import com.gastropolis.mensajeria.domain.model.SmsModel;

public interface ISmsClientPort {

    void sendSms(SmsModel smsModel);
}
