package dev.Rafael.GaragemAPTO.security;

import dev.Rafael.GaragemAPTO.entity.Cargo;
import lombok.Builder;

@Builder
public record JWTUserData(Long id,
                          String username,
                          Cargo cargo) {
}
