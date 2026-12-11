package dev.Rafael.GaragemAPTO.controller.request;

import io.swagger.v3.oas.annotations.media.Schema;

public record CarroRequest(@Schema(type = "string", description = "Modelo do carro")
                           String modelo,
                           @Schema(type = "string", description = "Placa do carro")
                           String placa,
                           @Schema(type = "number", description = "Id do responsável do carro")
                           Long responsavelId,
                           @Schema(type = "number", description = "Id da vaga do carro")
                           Long vagaId) {
}
