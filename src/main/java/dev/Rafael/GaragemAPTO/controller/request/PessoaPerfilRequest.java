package dev.Rafael.GaragemAPTO.controller.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record PessoaPerfilRequest(@Schema(type = "string", description = "Nome do usuário")
                                  @NotBlank
                                  String nome,
                                  @Schema(type = "string", description = "Email do usuário")
                                  @NotBlank
                                  @Email
                                  String email) {
}
