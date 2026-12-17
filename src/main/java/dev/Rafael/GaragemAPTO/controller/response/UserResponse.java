package dev.Rafael.GaragemAPTO.controller.response;

import dev.Rafael.GaragemAPTO.entity.Cargo;
import lombok.Builder;

@Builder
public record UserResponse(Long id,
                           String username,
                           Cargo cargo,
                           Long pessoaId) {
}
