package dev.Rafael.GaragemAPTO.mapper;

import dev.Rafael.GaragemAPTO.controller.request.VagaRequest;
import dev.Rafael.GaragemAPTO.controller.response.VagaResponse;
import dev.Rafael.GaragemAPTO.entity.Vaga;
import lombok.experimental.UtilityClass;

@UtilityClass
public class VagaMapper {

	public static Vaga toVaga(VagaRequest request) {
		return Vaga
				.builder()
				.numero(request.numero())
				.bloco(request.bloco())
				.build();


	}

	public static VagaResponse toVagaResponse(Vaga vaga) {
		return VagaResponse
				.builder()
				.id(vaga.getId())
				.numero(vaga.getNumero())
				.bloco(vaga.getBloco())
				.build();
	}
}
