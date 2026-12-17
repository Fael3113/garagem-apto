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

	@Operation(summary = "Listar todas as vagas",
			description = "Retorna a lista com todas as vagas cadastradas. Qualquer usuário autenticado.")
	@ApiResponse(responseCode = "200", description = "Lista de vagas retornada com sucesso")
	@ApiResponse(responseCode = "401", description = "Não autenticado")
	ResponseEntity<List<VagaResponse>> findAll();

	@Operation(summary = "Buscar vaga por ID",
			description = "Retorna os dados de uma vaga a partir do seu identificador. Qualquer usuário autenticado.")
	@ApiResponse(responseCode = "200", description = "Vaga encontrada")
	@ApiResponse(responseCode = "401", description = "Não autenticado")
	@ApiResponse(responseCode = "404", description = "Vaga não encontrada")
	ResponseEntity<VagaResponse> findById(Long id);

	@Operation(summary = "Cadastrar nova vaga",
			description = "Cria uma nova vaga com os dados informados. Apenas administrador.")
	@ApiResponse(responseCode = "201", description = "Vaga criada com sucesso")
	@ApiResponse(responseCode = "400", description = "Dados da requisição inválidos")
	@ApiResponse(responseCode = "401", description = "Não autenticado")
	@ApiResponse(responseCode = "403", description = "Apenas administrador")
	@ApiResponse(responseCode = "409", description = "Já existe vaga com esse número neste bloco")
	ResponseEntity<VagaResponse> save(VagaRequest request);

	@Operation(summary = "Atualizar vaga",
			description = "Atualiza os dados de uma vaga existente. Apenas administrador.")
	@ApiResponse(responseCode = "200", description = "Vaga atualizada com sucesso")
	@ApiResponse(responseCode = "400", description = "Dados da requisição inválidos")
	@ApiResponse(responseCode = "401", description = "Não autenticado")
	@ApiResponse(responseCode = "403", description = "Apenas administrador")
	@ApiResponse(responseCode = "404", description = "Vaga não encontrada")
	@ApiResponse(responseCode = "409", description = "Já existe vaga com esse número neste bloco")
	ResponseEntity<VagaResponse> update(Long id, VagaRequest request);

	@Operation(summary = "Excluir vaga",
			description = "Remove uma vaga a partir do seu identificador. Só é possível sem carro vinculado. Apenas administrador.")
	@ApiResponse(responseCode = "204", description = "Vaga excluída com sucesso")
	@ApiResponse(responseCode = "401", description = "Não autenticado")
	@ApiResponse(responseCode = "403", description = "Apenas administrador")
	@ApiResponse(responseCode = "404", description = "Vaga não encontrada")
	@ApiResponse(responseCode = "409", description = "Vaga possui carro vinculado")
	ResponseEntity<Void> delete(Long id);

}
