package dev.Rafael.GaragemAPTO.docs;

import dev.Rafael.GaragemAPTO.controller.request.CarroRequest;
import dev.Rafael.GaragemAPTO.controller.response.CarroResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;

import java.util.List;

@Tag(
	name = "Carro",
	description = "Endpoints responsáveis por gerenciar os carros"
)
public interface CarroControllerDoc {

	@Operation(
		summary = "Listar todos os carros",
		description = "Retorna a lista com todos os carros cadastrados."
	)
	@ApiResponse(responseCode = "200", description = "Lista de carros retornada com sucesso")
	ResponseEntity<List<CarroResponse>> findAll();

	@Operation(
		summary = "Buscar carro por ID",
		description = "Retorna os dados de um carro a partir do seu identificador."
	)
	@ApiResponse(responseCode = "200", description = "Carro encontrado")
	@ApiResponse(responseCode = "404", description = "Carro não encontrado")
	ResponseEntity<CarroResponse> findById(Long id);

	@Operation(
		summary = "Cadastrar novo carro",
		description = "Cria um novo carro com os dados informados."
	)
	@ApiResponse(responseCode = "201", description = "Carro criado com sucesso")
	@ApiResponse(responseCode = "400", description = "Dados da requisição inválidos")
	ResponseEntity<CarroResponse> save(CarroRequest request);

	@Operation(
		summary = "Excluir carro",
		description = "Remove um carro a partir do seu identificador."
	)
	@ApiResponse(responseCode = "204", description = "Carro excluído com sucesso")
	@ApiResponse(responseCode = "404", description = "Carro não encontrado")
	ResponseEntity<Void> delete(Long id);

	@Operation(
		summary = "Atualizar carro",
		description = "Atualiza os dados de um carro existente."
	)
	@ApiResponse(responseCode = "200", description = "Carro atualizado com sucesso")
	@ApiResponse(responseCode = "400", description = "Dados da requisição inválidos")
	@ApiResponse(responseCode = "404", description = "Carro não encontrado")
	ResponseEntity<CarroResponse> update(Long id, CarroRequest request);

}
