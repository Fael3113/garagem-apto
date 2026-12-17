package dev.Rafael.GaragemAPTO.controller.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

public record TransferirResponsavelRequest(@Schema(type = "number", description = "Id do responsável do carro")
                                           @NotNull(message = "Id do responsável obrigatório")
                                           Long responsavelId) {
}
