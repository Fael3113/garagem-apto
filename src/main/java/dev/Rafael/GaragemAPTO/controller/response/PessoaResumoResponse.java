package dev.Rafael.GaragemAPTO.controller.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

@Builder
public record PessoaResumoResponse(@Schema(type = "number", description = "Id do usuário")
                                   Long id,
                                   @Schema(type = "string", description = "Nome do usuário")
                                   String nome,
                                   @Schema(type = "string", description = "Email do usuário")
                                   String email,
                                   @Schema(type = "string", description = "Apartamento do usuário")
                                   String apartamento) {
}
