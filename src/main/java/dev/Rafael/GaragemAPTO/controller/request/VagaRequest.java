package dev.Rafael.GaragemAPTO.controller.request;

import io.swagger.v3.oas.annotations.media.Schema;

public record VagaRequest(@Schema(type = "string", description = "Número da vaga")
                          String numero,
                          @Schema(type = "string", description = "Bloco de localização da vaga")
                          String bloco) {
}
