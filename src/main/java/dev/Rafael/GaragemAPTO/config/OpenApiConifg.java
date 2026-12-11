package dev.Rafael.GaragemAPTO.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class OpenApiConifg {

	@Bean
	public OpenAPI apiInfo() {
		return new OpenAPI()
				.info(new Info()
					.title("Garagem APTO")
					.description("Um pequeno projeto para gerenciar vagas de automóveis em uma garagem de apartamento.")
					.version("1.0")
				);
	}
}
