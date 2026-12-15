package dev.Rafael.GaragemAPTO.controller.response;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Builder;

@Builder
public record LoginResponse(@Schema(type = "string", description = "Token do usuário")
                            String token) {
}
