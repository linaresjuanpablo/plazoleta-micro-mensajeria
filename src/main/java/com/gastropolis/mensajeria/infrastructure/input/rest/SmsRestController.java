package com.gastropolis.mensajeria.infrastructure.input.rest;

import com.gastropolis.mensajeria.application.dto.request.SendSmsRequestDto;
import com.gastropolis.mensajeria.application.dto.response.SmsResponseDto;
import com.gastropolis.mensajeria.application.handler.ISmsHandler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/sms")
@RequiredArgsConstructor
@Tag(name = "SMS", description = "Operaciones de envío de mensajes SMS")
public class SmsRestController {

    private final ISmsHandler smsHandler;

    @Operation(
            summary = "Enviar SMS al cliente (HU14)",
            description = "Envía un SMS de notificación al cliente indicando que su pedido está listo " +
                          "e incluye el PIN de seguridad para la recogida."
    )
    @ApiResponses(value = {
            @ApiResponse(
                    responseCode = "200",
                    description = "SMS enviado exitosamente",
                    content = @Content(schema = @Schema(implementation = SmsResponseDto.class))
            ),
            @ApiResponse(
                    responseCode = "400",
                    description = "Datos de entrada inválidos"
            ),
            @ApiResponse(
                    responseCode = "401",
                    description = "Token JWT no válido o ausente"
            ),
            @ApiResponse(
                    responseCode = "500",
                    description = "Error al enviar el SMS a través de Twilio"
            )
    })
    @PostMapping("/send")
    public ResponseEntity<SmsResponseDto> sendSms(@Valid @RequestBody SendSmsRequestDto sendSmsRequestDto) {
        SmsResponseDto response = smsHandler.sendSms(sendSmsRequestDto);
        return ResponseEntity.ok(response);
    }
}
