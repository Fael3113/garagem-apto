package dev.Rafael.GaragemAPTO.docs;

import dev.Rafael.GaragemAPTO.controller.request.PessoaRequest;
import dev.Rafael.GaragemAPTO.controller.response.PessoaResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Tag(
	name = "Pessoas",
	description = "Endpoints para gerenciamento de pessoas"
)
public interface PessoaControllerDoc {

	@Operation(
		summary = "Listar todas as pessoas",
		description = "Retorna a lista com todas as pessoas cadastradas."
	)
	@ApiResponse(responseCode = "200", description = "Lista de pessoas retornada com sucesso")
	ResponseEntity<List<PessoaResponse>> findAll();

	@Operation(
		summary = "Buscar pessoa por ID",
		description = "Retorna os dados de uma pessoa a partir do seu identificador."
	)
	@ApiResponse(responseCode = "200", description = "Pessoa encontrada")
	@ApiResponse(responseCode = "404", description = "Pessoa não encontrada")
	ResponseEntity<PessoaResponse> findById(Long id);

	@Operation(
		summary = "Cadastrar nova pessoa",
		description = "Cria uma nova pessoa com os dados informados."
	)
	@ApiResponse(responseCode = "201", description = "Pessoa criada com sucesso")
	@ApiResponse(responseCode = "400", description = "Dados da requisição inválidos")
	ResponseEntity<PessoaResponse> save(PessoaRequest request);

	@Operation(
		summary = "Excluir pessoa",
		description = "Remove uma pessoa a partir do seu identificador."
	)
	@ApiResponse(responseCode = "204", description = "Pessoa excluída com sucesso")
	@ApiResponse(responseCode = "404", description = "Pessoa não encontrada")
	ResponseEntity<Void> delete(Long id);

	@Operation(
		summary = "Atualizar pessoa",
		description = "Atualiza os dados de uma pessoa existente."
	)
	@ApiResponse(responseCode = "200", description = "Pessoa atualizada com sucesso")
	@ApiResponse(responseCode = "400", description = "Dados da requisição inválidos")
	@ApiResponse(responseCode = "404", description = "Pessoa não encontrada")
	ResponseEntity<PessoaResponse> update(Long id, PessoaRequest request);

	@Operation(
		summary = "Buscar pessoa pelo nome",
		description = "Procura pessoas pelo nome fornecido"
	)
	@ApiResponse(responseCode = "200", description = "Pessoa encontrado com sucesso")
	@ApiResponse(responseCode = "400", description = "Dados da requisição inválidos")
	@ApiResponse(responseCode = "404", description = "Pessoa não encoontrada")
	ResponseEntity<List<PessoaResponse>> findByNome(@RequestParam String nome);
}
