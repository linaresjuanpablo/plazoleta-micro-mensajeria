package com.gastropolis.mensajeria.domain.api;

import com.gastropolis.mensajeria.domain.model.SmsModel;

public interface ISmsServicePort {

    void sendSms(SmsModel smsModel);
}
