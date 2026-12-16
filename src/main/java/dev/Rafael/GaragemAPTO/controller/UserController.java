package dev.Rafael.GaragemAPTO.controller;

import dev.Rafael.GaragemAPTO.controller.request.AlterarSenhaRequest;
import dev.Rafael.GaragemAPTO.docs.UserControllerDoc;
import dev.Rafael.GaragemAPTO.exceptions.SenhaAtualIncorretaException;
import dev.Rafael.GaragemAPTO.security.JWTUserData;
import dev.Rafael.GaragemAPTO.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController implements UserControllerDoc {

	private UserService userService;

	@PutMapping("/me/senha")
	@PreAuthorize("hasRole('MORADOR')")
	public ResponseEntity<Void> alterarSenha(@AuthenticationPrincipal JWTUserData userData,
	                                         @Valid @RequestBody AlterarSenhaRequest request) throws SenhaAtualIncorretaException {
		userService.alterarSenha(userData.id(), request);
		return ResponseEntity.noContent().build();
	}

}
