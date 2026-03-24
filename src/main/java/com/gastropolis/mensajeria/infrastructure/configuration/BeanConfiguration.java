package com.gastropolis.mensajeria.infrastructure.configuration;

import com.gastropolis.mensajeria.domain.api.ISmsServicePort;
import com.gastropolis.mensajeria.domain.spi.ISmsClientPort;
import com.gastropolis.mensajeria.domain.usecase.SmsUseCase;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class BeanConfiguration {

    @Bean
    public ISmsServicePort smsServicePort(ISmsClientPort smsClientPort) {
        return new SmsUseCase(smsClientPort);
    }
}
