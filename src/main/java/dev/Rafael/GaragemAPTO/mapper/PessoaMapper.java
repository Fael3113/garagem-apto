package dev.Rafael.GaragemAPTO.mapper;

import dev.Rafael.GaragemAPTO.controller.request.PessoaRequest;
import dev.Rafael.GaragemAPTO.controller.response.PessoaResponse;
import dev.Rafael.GaragemAPTO.controller.response.PessoaResumoResponse;
import dev.Rafael.GaragemAPTO.entity.Pessoa;
import lombok.experimental.UtilityClass;

@UtilityClass
public class PessoaMapper {

	public static Pessoa toPessoa(PessoaRequest request) {
		return Pessoa
				.builder()
				.nome(request.nome()).
				cpf(request.cpf())
				.email(request.email())
				.apartamento(request.apartamento())
				.build();

	}

	public static PessoaResponse toPessoaResponse(Pessoa pessoa) {
		return PessoaResponse
				.builder()
				.id(pessoa.getId())
				.nome(pessoa.getNome())
				.cpf(pessoa.getCpf())
				.email(pessoa.getEmail())
				.apartamento(pessoa.getApartamento())
				.build();

	}

	public static PessoaResumoResponse toPessoaResumoResponse(Pessoa pessoa) {
		return PessoaResumoResponse.builder()
				.id(pessoa.getId())
				.nome(pessoa.getNome())
				.email(pessoa.getEmail())
				.apartamento(pessoa.getApartamento())
				.build();
	}
}
