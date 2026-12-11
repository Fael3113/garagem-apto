package dev.Rafael.GaragemAPTO.controller.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

@Builder
public record VagaResponse(@Schema(type = "number", description = "Id da vaga")
                           Long id,
                           @Schema(type = "string", description = "Número da vaga")
                           String numero,
                           @Schema(type = "string", description = "Bloco de localização da vaga")
                           String bloco) {
}
