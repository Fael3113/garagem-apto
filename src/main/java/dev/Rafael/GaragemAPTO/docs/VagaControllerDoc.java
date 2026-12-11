package dev.Rafael.GaragemAPTO.docs;

import dev.Rafael.GaragemAPTO.controller.request.VagaRequest;
import dev.Rafael.GaragemAPTO.controller.response.VagaResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;

import java.util.List;

@Tag(
	name = "Vagas",
	description = "Endpoints para gerenciamento de vagas"
)

public interface VagaControllerDoc {

	@Operation(
		summary = "Listar todas as vagas",
		description = "Retorna a lista com todas as vagas cadastradas."
	)
	@ApiResponse(responseCode = "200", description = "Lista de vagas retornada com sucesso")
	ResponseEntity<List<VagaResponse>> findAll();

	@Operation(
		summary = "Buscar vaga por ID",
		description = "Retorna os dados de uma vaga a partir do seu identificador."
	)
	@ApiResponse(responseCode = "200", description = "Vaga encontrada")
	@ApiResponse(responseCode = "404", description = "Vaga não encontrada")
	ResponseEntity<VagaResponse> findById(Long id);

	@Operation(
		summary = "Cadastrar nova vaga",
		description = "Cria uma nova vaga com os dados informados."
	)
	@ApiResponse(responseCode = "201", description = "Vaga criada com sucesso")
	@ApiResponse(responseCode = "400", description = "Dados da requisição inválidos")
	ResponseEntity<VagaResponse> save(VagaRequest request);

	@Operation(
		summary = "Excluir vaga",
		description = "Remove uma vaga a partir do seu identificador"
	)
	@ApiResponse(responseCode = "204", description = "Vaga excluída com sucesso")
	@ApiResponse(responseCode = "404", description = "Vaga não encontrada")
	ResponseEntity<Void> delete(Long id);

	@Operation(
		summary = "Atualizar vaga",
		description = "Atualiza os dados de uma vaga existente"
	)
	@ApiResponse(responseCode = "200", description = "Vaga atualizada com sucesso")
	@ApiResponse(responseCode = "400", description = "Dados da requisição inválidos")
	@ApiResponse(responseCode = "404", description = "Vaga não encontrada")
	ResponseEntity<VagaResponse> update(Long id, VagaRequest request);

}
