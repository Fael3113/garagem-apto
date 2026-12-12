package dev.Rafael.GaragemAPTO.controller.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

@Builder
public record CarroResponse(@Schema(type = "number", description = "Id do carro")
                            Long id,
                            @Schema(type = "string", description = "Modelo do carro")
                            String modelo,
                            @Schema(type = "string", description = "Placa do carro")
                            String placa,
                            @Schema(type = "string", description = "Nome do responsavel do carro")
                            String responsavel,
                            @Schema(type = "string", description = "Numero da vaga do carro")
                            String vaga) {
}
