package dev.Rafael.GaragemAPTO.mapper;

import dev.Rafael.GaragemAPTO.controller.request.CarroRequest;
import dev.Rafael.GaragemAPTO.controller.response.CarroResponse;
import dev.Rafael.GaragemAPTO.controller.response.CarroResumoResponse;
import dev.Rafael.GaragemAPTO.entity.Carro;
import dev.Rafael.GaragemAPTO.entity.Pessoa;
import dev.Rafael.GaragemAPTO.entity.Vaga;
import lombok.experimental.UtilityClass;

@UtilityClass
public class CarroMapper {

	public static Carro toCarro(CarroRequest request, Pessoa pessoa, Vaga vaga) {
		return Carro
				.builder()
				.modelo(request.modelo())
				.placa(request.placa())
				.responsavel(pessoa)
				.vaga(vaga)
				.build();
	}

	public static CarroResponse toCarroResponse(Carro carro) {
		return CarroResponse
				.builder()
				.id(carro.getId())
				.modelo(carro.getModelo())
				.placa(carro.getPlaca())
				.responsavel(carro.getResponsavel().getNome())
				.vaga(carro.getVaga().getNumero())
				.build();
	}

	public static CarroResumoResponse toCarroResumoResponse(Carro carro) {
		return CarroResumoResponse.builder()
				.modelo(carro.getModelo())
				.placa(carro.getPlaca())
				.email(carro.getResponsavel().getEmail())
				.build();
	}
}
