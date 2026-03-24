package com.gastropolis.mensajeria.infrastructure.out.twilio;

import com.gastropolis.mensajeria.domain.exception.SmsSendException;
import com.gastropolis.mensajeria.domain.model.SmsModel;
import com.gastropolis.mensajeria.domain.spi.ISmsClientPort;
import com.twilio.exception.ApiException;
import com.twilio.rest.api.v2010.account.Message;
import com.twilio.type.PhoneNumber;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("!local")
public class TwilioSmsAdapter implements ISmsClientPort {

    @Value("${twilio.phone-number}")
    private String fromPhoneNumber;

    @Override
    public void sendSms(SmsModel smsModel) {
        try {
            Message.creator(
                    new PhoneNumber(smsModel.getPhoneNumber()),
                    new PhoneNumber(fromPhoneNumber),
                    smsModel.getMessage()
            ).create();
        } catch (ApiException e) {
            throw new SmsSendException("Error al enviar SMS al número " + smsModel.getPhoneNumber() + ": " + e.getMessage(), e);
        } catch (Exception e) {
            throw new SmsSendException("Error inesperado al enviar SMS: " + e.getMessage(), e);
        }
    }
}
