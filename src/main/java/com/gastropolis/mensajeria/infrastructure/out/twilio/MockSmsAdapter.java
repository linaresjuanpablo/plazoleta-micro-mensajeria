package com.gastropolis.mensajeria.infrastructure.out.twilio;

import com.gastropolis.mensajeria.domain.model.SmsModel;
import com.gastropolis.mensajeria.domain.spi.ISmsClientPort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("local")
public class MockSmsAdapter implements ISmsClientPort {

    private static final Logger log = LoggerFactory.getLogger(MockSmsAdapter.class);

    @Override
    public void sendSms(SmsModel smsModel) {
        log.info("[MOCK SMS] Para: {} | Mensaje: {}", smsModel.getPhoneNumber(), smsModel.getMessage());
    }
}
