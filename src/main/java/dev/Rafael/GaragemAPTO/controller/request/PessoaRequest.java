package dev.Rafael.GaragemAPTO.controller.request;

import io.swagger.v3.oas.annotations.media.Schema;

public record PessoaRequest (@Schema(type = "string", description = "Nome da pessoa")
                             String nome,
                             @Schema(type = "string", description = "CPF da pessoa")
                             String cpf,
                             @Schema(type = "string", description = "Email da pessoa")
                             String email,
                             @Schema(type = "string", description = "Apartamento da pessoa")
                             String apartamento) {
}
