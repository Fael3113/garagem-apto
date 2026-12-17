package dev.Rafael.GaragemAPTO.docs;

import dev.Rafael.GaragemAPTO.controller.request.CarroRequest;
import dev.Rafael.GaragemAPTO.controller.request.TransferirResponsavelRequest;
import dev.Rafael.GaragemAPTO.controller.response.CarroResponse;
import dev.Rafael.GaragemAPTO.controller.response.CarroResumoResponse;
import dev.Rafael.GaragemAPTO.security.JWTUserData;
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

	@Operation(summary = "Cadastrar meu carro",
			description = "Cria um carro tendo o morador autenticado como responsável. A vaga precisa estar livre.")
	@ApiResponse(responseCode = "201", description = "Carro criado com sucesso")
	@ApiResponse(responseCode = "400", description = "Dados da requisição inválidos")
	@ApiResponse(responseCode = "401", description = "Não autenticado")
	@ApiResponse(responseCode = "403", description = "Apenas moradores")
	@ApiResponse(responseCode = "404", description = "Vaga não encontrada")
	@ApiResponse(responseCode = "409", description = "Perfil não cadastrado, responsável já possui carro, vaga ocupada ou placa já cadastrada")
	ResponseEntity<CarroResponse> save(JWTUserData userData, CarroRequest request);

	@Operation(summary = "Listar meu carros",
			description = "Retorna o carro do morador autenticado.")
	@ApiResponse(responseCode = "200", description = "Lista de carros retornada com sucesso")
	@ApiResponse(responseCode = "401", description = "Não autenticado")
	@ApiResponse(responseCode = "403", description = "Apenas moradores")
	@ApiResponse(responseCode = "409", description = "Perfil ainda não cadastrado")
	ResponseEntity<List<CarroResponse>> findMeu(JWTUserData userData);

	@Operation(summary = "Listar todos os carros",
			description = "Retorna a lista com todos os carros cadastrados. Apenas administrador.")
	@ApiResponse(responseCode = "200", description = "Lista de carros retornada com sucesso")
	@ApiResponse(responseCode = "401", description = "Não autenticado")
	@ApiResponse(responseCode = "403", description = "Apenas administrador")
	ResponseEntity<List<CarroResponse>> findAll();

	@Operation(summary = "Transferir responsável",
			description = "Troca o responsável de um carro. O novo responsável não pode ter outro carro. Apenas administrador.")
	@ApiResponse(responseCode = "200", description = "Responsável alterado com sucesso")
	@ApiResponse(responseCode = "400", description = "Dados da requisição inválidos")
	@ApiResponse(responseCode = "401", description = "Não autenticado")
	@ApiResponse(responseCode = "403", description = "Apenas administrador")
	@ApiResponse(responseCode = "404", description = "Carro ou pessoa não encontrados")
	@ApiResponse(responseCode = "409", description = "Novo responsável já possui carro")
	ResponseEntity<CarroResponse> transferirResponsavel(Long id, TransferirResponsavelRequest request);

	@Operation(summary = "Buscar carro por ID",
			description = "Retorna os dados de um carro. O administrador acessa qualquer um, o morador apenas os seus.")
	@ApiResponse(responseCode = "200", description = "Carro encontrado")
	@ApiResponse(responseCode = "401", description = "Não autenticado")
	@ApiResponse(responseCode = "404", description = "Carro não encontrado")
	ResponseEntity<CarroResponse> findById(JWTUserData userData, Long id);

	@Operation(summary = "Atualizar carro",
			description = "Altera modelo, placa e vaga. O administrador altera qualquer carro, o morador apenas os seus.")
	@ApiResponse(responseCode = "200", description = "Carro atualizado com sucesso")
	@ApiResponse(responseCode = "400", description = "Dados da requisição inválidos")
	@ApiResponse(responseCode = "401", description = "Não autenticado")
	@ApiResponse(responseCode = "404", description = "Carro ou vaga não encontrados")
	@ApiResponse(responseCode = "409", description = "Vaga ocupada ou placa já cadastrada")
	ResponseEntity<CarroResponse> update(JWTUserData userData, Long id, CarroRequest request);

	@Operation(summary = "Excluir carro",
			description = "Remove um carro. O administrador remove qualquer um, o morador apenas os seus.")
	@ApiResponse(responseCode = "204", description = "Carro excluído com sucesso")
	@ApiResponse(responseCode = "401", description = "Não autenticado")
	@ApiResponse(responseCode = "404", description = "Carro não encontrado")
	ResponseEntity<Void> delete(JWTUserData userData, Long id);

	@Operation(summary = "Buscar carro por placa",
			description = "Retorna modelo, placa e apartamento do responsável, para localizar quem ocupa uma vaga. Qualquer usuário autenticado.")
	@ApiResponse(responseCode = "200", description = "Carro encontrado")
	@ApiResponse(responseCode = "401", description = "Não autenticado")
	@ApiResponse(responseCode = "404", description = "Carro não encontrado")
	ResponseEntity<CarroResumoResponse> findByPlaca(String placa);

}
