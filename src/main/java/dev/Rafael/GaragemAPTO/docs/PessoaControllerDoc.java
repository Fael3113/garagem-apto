package dev.Rafael.GaragemAPTO.docs;

import dev.Rafael.GaragemAPTO.controller.request.PessoaPerfilRequest;
import dev.Rafael.GaragemAPTO.controller.request.PessoaRequest;
import dev.Rafael.GaragemAPTO.controller.response.PessoaResponse;
import dev.Rafael.GaragemAPTO.controller.response.PessoaResumoResponse;
import dev.Rafael.GaragemAPTO.security.JWTUserData;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;

import java.util.List;

@Tag(
	name = "Pessoa",
	description = "Perfil dos moradores e gestão de pessoas"
)
public interface PessoaControllerDoc {

	@Operation(summary = "Completar perfil do morador",
			description = "Cria a Pessoa do morador autenticado e a vincula ao seu usuário. Só pode ser feito uma vez.")
	@ApiResponse(responseCode = "201", description = "Perfil criado")
	@ApiResponse(responseCode = "400", description = "Dados inválidos")
	@ApiResponse(responseCode = "401", description = "Não autenticado")
	@ApiResponse(responseCode = "403", description = "Apenas moradores")
	@ApiResponse(responseCode = "409", description = "Perfil já cadastrado, ou CPF/email já em uso")
	ResponseEntity<PessoaResponse> criarMeuPerfil(JWTUserData userData, PessoaRequest request);

	@Operation(summary = "Ver meu perfil",
			description = "Retorna a Pessoa vinculada ao morador autenticado.")
	@ApiResponse(responseCode = "200", description = "Perfil encontrado")
	@ApiResponse(responseCode = "401", description = "Não autenticado")
	@ApiResponse(responseCode = "403", description = "Apenas moradores")
	@ApiResponse(responseCode = "409", description = "Perfil ainda não cadastrado")
	ResponseEntity<PessoaResponse> buscarMeuPerfil(JWTUserData userData);

	@Operation(summary = "Atualizar meu perfil",
			description = "Permite ao morador alterar apenas nome e email. CPF e apartamento só o administrador altera.")
	@ApiResponse(responseCode = "200", description = "Perfil atualizado")
	@ApiResponse(responseCode = "400", description = "Dados inválidos")
	@ApiResponse(responseCode = "401", description = "Não autenticado")
	@ApiResponse(responseCode = "403", description = "Apenas moradores")
	@ApiResponse(responseCode = "409", description = "Perfil não cadastrado ou email já em uso")
	ResponseEntity<PessoaResponse> atualizarMeuPerfil(JWTUserData userData, PessoaPerfilRequest request);

	@Operation(summary = "Listar pessoas",
			description = "Lista todas as pessoas sem CPF. Apenas administrador.")
	@ApiResponse(responseCode = "200", description = "Lista de pessoas")
	@ApiResponse(responseCode = "401", description = "Não autenticado")
	@ApiResponse(responseCode = "403", description = "Apenas administrador")
	ResponseEntity<List<PessoaResumoResponse>> findAll();

	@Operation(summary = "Buscar pessoas por nome",
			description = "Busca parcial por nome, sem CPF. Apenas administrador.")
	@ApiResponse(responseCode = "200", description = "Pessoas encontradas")
	@ApiResponse(responseCode = "401", description = "Não autenticado")
	@ApiResponse(responseCode = "403", description = "Apenas administrador")
	@ApiResponse(responseCode = "404", description = "Nenhuma pessoa encontrada")
	ResponseEntity<List<PessoaResumoResponse>> findByNome(String nome);

	@Operation(summary = "Buscar pessoa por id",
			description = "Retorna os dados completos de uma pessoa. Apenas administrador.")
	@ApiResponse(responseCode = "200", description = "Pessoa encontrada")
	@ApiResponse(responseCode = "401", description = "Não autenticado")
	@ApiResponse(responseCode = "403", description = "Apenas administrador")
	@ApiResponse(responseCode = "404", description = "Pessoa não encontrada")
	ResponseEntity<PessoaResponse> findById(Long id);

//	@Operation(summary = "Atualizar pessoa",
//			description = "Atualiza todos os dados de uma pessoa. Apenas administrador.")
//	@ApiResponse(responseCode = "200", description = "Pessoa atualizada")
//	@ApiResponse(responseCode = "400", description = "Dados inválidos")
//	@ApiResponse(responseCode = "401", description = "Não autenticado")
//	@ApiResponse(responseCode = "403", description = "Apenas administrador")
//	@ApiResponse(responseCode = "404", description = "Pessoa não encontrada")
//	@ApiResponse(responseCode = "409", description = "CPF ou email já em uso")
//	ResponseEntity<PessoaResponse> update(Long id, PessoaRequest request);

	@Operation(summary = "Excluir pessoa",
			description = "Exclui a pessoa e desvincula do usuário. Só é possível sem carros vinculados. Apenas administrador.")
	@ApiResponse(responseCode = "204", description = "Pessoa excluída")
	@ApiResponse(responseCode = "401", description = "Não autenticado")
	@ApiResponse(responseCode = "403", description = "Apenas administrador")
	@ApiResponse(responseCode = "404", description = "Pessoa não encontrada")
	@ApiResponse(responseCode = "409", description = "Pessoa possui carros vinculados")
	ResponseEntity<Void> delete(Long id);
}
