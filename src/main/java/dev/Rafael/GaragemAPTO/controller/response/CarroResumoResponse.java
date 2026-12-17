package dev.Rafael.GaragemAPTO.controller.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

@Builder
public record CarroResumoResponse(@Schema(type = "string", description = "Modelo do carro")
                                  String modelo,
                                  @Schema(type = "string", description = "Placa do carro")
                                  String placa,
                                  @Schema(type = "string", description = "Email de contato do responsável")
                                  String email) {
}
