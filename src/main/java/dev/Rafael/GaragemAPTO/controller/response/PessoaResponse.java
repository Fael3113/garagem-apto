package dev.Rafael.GaragemAPTO.controller.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

@Builder
public record PessoaResponse(@Schema(type = "number", description = "Id da pessoa")
                             Long id,
                             @Schema(type = "string", description = "Nome da pessoa")
                             String nome,
                             @Schema(type = "string", description = "CPF da pessoa")
                             String cpf,
                             @Schema(type = "string", description = "Email da pessoa")
                             String email,
                             @Schema(type = "string", description = "Apartamento da pessoa")
                             String apartamento) {
}
