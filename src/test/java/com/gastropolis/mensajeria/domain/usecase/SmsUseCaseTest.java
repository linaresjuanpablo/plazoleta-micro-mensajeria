package com.gastropolis.mensajeria.domain.usecase;

import com.gastropolis.mensajeria.domain.model.SmsModel;
import com.gastropolis.mensajeria.domain.spi.ISmsClientPort;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class SmsUseCaseTest {

    @Mock
    private ISmsClientPort smsClientPort;

    @InjectMocks
    private SmsUseCase smsUseCase;

    // -------------------------------------------------------------------------
    // sendSms – delegates to client port
    // -------------------------------------------------------------------------

    @Test
    void sendSms_delegatesToSmsClientPort() {
        SmsModel smsModel = new SmsModel("+573001234567", "Su pedido está listo");

        smsUseCase.sendSms(smsModel);

        verify(smsClientPort).sendSms(smsModel);
        verifyNoMoreInteractions(smsClientPort);
    }

    @Test
    void sendSms_passesExactModelToClientPort() {
        SmsModel smsModel = new SmsModel("+571987654321", "Pedido entregado exitosamente");

        smsUseCase.sendSms(smsModel);

        verify(smsClientPort, times(1)).sendSms(smsModel);
    }
}
