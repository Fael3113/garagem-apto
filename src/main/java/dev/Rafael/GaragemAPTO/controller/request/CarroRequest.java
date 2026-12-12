package dev.Rafael.GaragemAPTO.controller.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

public record CarroRequest(@Schema(type = "string", description = "Modelo do carro")
                           String modelo,
                           @Schema(type = "string", description = "Placa do carro")
                           String placa,
                           @Schema(type = "number", description = "Id do responsável do carro")
                           @NotNull(message = "Id do responsável obrigatório")
                           Long responsavelId,
                           @Schema(type = "number", description = "Id da vaga do carro")
                           @NotNull(message = "Id da vaga obrigatório")
                           Long vagaId) {
}
