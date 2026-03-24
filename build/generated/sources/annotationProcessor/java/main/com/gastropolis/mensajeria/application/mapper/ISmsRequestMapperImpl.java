package com.gastropolis.mensajeria.application.mapper;

import com.gastropolis.mensajeria.application.dto.request.SendSmsRequestDto;
import com.gastropolis.mensajeria.domain.model.SmsModel;
import javax.annotation.processing.Generated;
import org.springframework.stereotype.Component;

@Generated(
    value = "org.mapstruct.ap.MappingProcessor",
    date = "2026-03-23T18:44:42-0500",
    comments = "version: 1.5.5.Final, compiler: IncrementalProcessingEnvironment from gradle-language-java-8.2.jar, environment: Java 17.0.9 (Amazon.com Inc.)"
)
@Component
public class ISmsRequestMapperImpl implements ISmsRequestMapper {

    @Override
    public SmsModel toModel(SendSmsRequestDto sendSmsRequestDto) {
        if ( sendSmsRequestDto == null ) {
            return null;
        }

        SmsModel smsModel = new SmsModel();

        smsModel.setPhoneNumber( sendSmsRequestDto.getPhoneNumber() );
        smsModel.setMessage( sendSmsRequestDto.getMessage() );

        return smsModel;
    }
}
