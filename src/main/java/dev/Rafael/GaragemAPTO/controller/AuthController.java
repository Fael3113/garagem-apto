package dev.Rafael.GaragemAPTO.controller;

import dev.Rafael.GaragemAPTO.controller.request.LoginRequest;
import dev.Rafael.GaragemAPTO.controller.request.UserRequest;
import dev.Rafael.GaragemAPTO.controller.response.LoginResponse;
import dev.Rafael.GaragemAPTO.controller.response.UserResponse;
import dev.Rafael.GaragemAPTO.entity.User;
import dev.Rafael.GaragemAPTO.exceptions.UsernameOrPasswordInvalidException;
import dev.Rafael.GaragemAPTO.mapper.UserMapper;
import dev.Rafael.GaragemAPTO.security.TokenService;
import dev.Rafael.GaragemAPTO.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/public")
@RequiredArgsConstructor
public class AuthController {

	private final UserService userService;
	private final AuthenticationManager authenticationManager;
	private final TokenService tokenService;

	@PostMapping("/register")
	public ResponseEntity<UserResponse> register(@Valid @RequestBody UserRequest request){
		User savedUser = userService.save(UserMapper.toUser(request));
		return ResponseEntity.status(HttpStatus.CREATED).body(UserMapper.toUserResponse(savedUser));
	}

	@PostMapping("/login")
	public ResponseEntity<LoginResponse> login(@Valid @RequestBody LoginRequest request){
		try {
			UsernamePasswordAuthenticationToken userAndPass = new UsernamePasswordAuthenticationToken(request.username(), request.password());
			Authentication authentication = authenticationManager.authenticate(userAndPass);

			User user = (User) authentication.getPrincipal();
			String token = tokenService.generateToken(user);

			return ResponseEntity.ok(new LoginResponse(token));
		} catch (BadCredentialsException e) {
			throw new UsernameOrPasswordInvalidException("Usuário ou senha inválido.");
		}
	}

}
