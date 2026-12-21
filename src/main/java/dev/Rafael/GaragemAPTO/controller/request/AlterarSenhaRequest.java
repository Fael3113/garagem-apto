package dev.Rafael.GaragemAPTO.controller.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AlterarSenhaRequest(@Schema(type = "string", description = "Senha antiga do usuário")
                                  @NotBlank
                                  @Size(min = 8, max = 72)
                                  String senhaAtual,
                                  @Schema(type = "string", description = "Senha nova do usuário")
                                  @NotBlank
                                  @Size(min = 8, max = 72)
                                  String novaSenha) {
}
