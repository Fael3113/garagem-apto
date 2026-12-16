package dev.Rafael.GaragemAPTO.docs;

import dev.Rafael.GaragemAPTO.controller.request.AlterarSenhaRequest;
import dev.Rafael.GaragemAPTO.exceptions.SenhaAtualIncorretaException;
import dev.Rafael.GaragemAPTO.security.JWTUserData;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.ResponseEntity;

@Tag(
	name = "Usuário",
	description = "Dados da conta do usuário autenticado"
)
public interface UserControllerDoc {

	@Operation(summary = "Alterar minha senha",
			description = "Troca a senha do usuário autenticado, exigindo a senha atual.")
	@ApiResponse(responseCode = "204", description = "Senha alterada")
	@ApiResponse(responseCode = "400", description = "Dados inválidos ou senha atual incorreta")
	@ApiResponse(responseCode = "401", description = "Não autenticado")
	ResponseEntity<Void> alterarSenha(JWTUserData userData, AlterarSenhaRequest request) throws SenhaAtualIncorretaException;

}
