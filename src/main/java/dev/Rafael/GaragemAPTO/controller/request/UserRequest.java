package dev.Rafael.GaragemAPTO.controller.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;

public record UserRequest(@Schema(type = "string", description = "Username do usuário")
                          @NotBlank
                          String username,
                          @Schema(type = "password", description = "Senha do usuário")
                          @NotBlank
                          String password) {
}
