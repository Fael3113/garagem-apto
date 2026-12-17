package dev.Rafael.GaragemAPTO.security;

import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.auth0.jwt.interfaces.DecodedJWT;
import dev.Rafael.GaragemAPTO.entity.Cargo;
import dev.Rafael.GaragemAPTO.entity.User;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.Optional;

@Component
public class TokenService {

	@Value("${garagemAPTO.security.secret}")
	private String secret;

	public String generateToken(User user) {
		Algorithm algorithm = Algorithm.HMAC256(secret);

		return JWT.create()
				.withSubject(user.getUsername())
				.withClaim("userId", user.getId())
				.withClaim("cargo", user.getCargo().name())
				.withExpiresAt(Instant.now().plusSeconds(86400))
				.withIssuedAt(Instant.now())
				.withIssuer("API garagemAPTO")
				.sign(algorithm);
	}

	public Optional<JWTUserData> verifyToken(String token) {
		try {
			Algorithm algorithm = Algorithm.HMAC256(secret);

			DecodedJWT jwt = JWT.require(algorithm)
					.withIssuer("API garagemAPTO")
					.build()
					.verify(token);

			Cargo cargo = Cargo.valueOf(jwt.getClaim("cargo").asString());

			if (cargo == null){
				return Optional.empty();
			}

			return Optional.of(JWTUserData.builder()
					.id(jwt.getClaim("userId").asLong())
					.username(jwt.getClaim("username").asString())
					.cargo(cargo)
					.build());

		} catch (JWTVerificationException e) {
			return Optional.empty();
		}
	}

}
