package dev.Rafael.GaragemAPTO.controller.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Size;

public record VagaRequest(@Schema(type = "string", description = "Número da vaga")
                          @Size(max = 10)
                          String numero,
                          @Schema(type = "string", description = "Bloco de localização da vaga")
                          @Size(max = 10)
                          String bloco) {
}
