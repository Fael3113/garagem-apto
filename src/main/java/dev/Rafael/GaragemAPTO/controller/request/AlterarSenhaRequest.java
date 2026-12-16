package dev.Rafael.GaragemAPTO.controller.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

public record AlterarSenhaRequest(@Schema(type = "string", description = "Senha antiga do usuário")
                                  @NotBlank
                                  String senhaAtual,
                                  @Schema(type = "string", description = "Senha nova do usuário")
                                  @NotBlank
                                  String novaSenha) {
}
