package dev.Rafael.GaragemAPTO.controller;

import dev.Rafael.GaragemAPTO.controller.request.PessoaPerfilRequest;
import dev.Rafael.GaragemAPTO.controller.request.PessoaRequest;
import dev.Rafael.GaragemAPTO.controller.response.PessoaResponse;
import dev.Rafael.GaragemAPTO.controller.response.PessoaResumoResponse;
import dev.Rafael.GaragemAPTO.docs.PessoaControllerDoc;
import dev.Rafael.GaragemAPTO.entity.Pessoa;
import dev.Rafael.GaragemAPTO.mapper.PessoaMapper;
import dev.Rafael.GaragemAPTO.security.JWTUserData;
import dev.Rafael.GaragemAPTO.service.PessoaService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pessoa")
@RequiredArgsConstructor
public class PessoaController implements PessoaControllerDoc {

	private final PessoaService pessoaService;

	//MORADOR

	@PostMapping("/me")
	@PreAuthorize("hasRole('MORADOR')")
	public ResponseEntity<PessoaResponse> criarMeuPerfil(@AuthenticationPrincipal JWTUserData userData,
	                                                     @Valid @RequestBody PessoaRequest request) {
		Pessoa saved = pessoaService.criarMeuPerfil(userData.id(), PessoaMapper.toPessoa(request));
		return ResponseEntity.status(HttpStatus.CREATED).body(PessoaMapper.toPessoaResponse(saved));
	}

	@GetMapping("/me")
	@PreAuthorize("hasRole('MORADOR')")
	public ResponseEntity<PessoaResponse> buscarMeuPerfil(@AuthenticationPrincipal JWTUserData userData) {
		return ResponseEntity.ok(PessoaMapper.toPessoaResponse(pessoaService.buscarMeuPerfil(userData.id())));
	}

	@PutMapping("/me")
	@PreAuthorize("hasRole('MORADOR')")
	public ResponseEntity<PessoaResponse> atualizarMeuPerfil(@AuthenticationPrincipal JWTUserData userData,
	                                                         @Valid @RequestBody PessoaPerfilRequest request) {
		Pessoa updated = pessoaService.atualizarMeuPerfil(userData.id(), request);
		return ResponseEntity.ok(PessoaMapper.toPessoaResponse(updated));
	}

	//ADMIN

	@GetMapping
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<List<PessoaResumoResponse>> findAll() {
		return ResponseEntity.ok(pessoaService.findAll().stream()
				.map(PessoaMapper::toPessoaResumoResponse)
				.toList());
	}

	@GetMapping(value = "/search", params = "nome")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<List<PessoaResumoResponse>> findByNome(@RequestParam String nome) {
		return ResponseEntity.ok(pessoaService.findByNome(nome).stream()
				.map(PessoaMapper::toPessoaResumoResponse)
				.toList());
	}

	@GetMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<PessoaResponse> findById(@PathVariable Long id) {
		return ResponseEntity.ok(PessoaMapper.toPessoaResponse(pessoaService.findById(id)));
	}

//	@PutMapping("/{id}")
//	@PreAuthorize("hasRole('ADMIN')")
//	public ResponseEntity<PessoaResponse> update(@PathVariable Long id, @Valid @RequestBody PessoaRequest request) {
//		return ResponseEntity.ok(PessoaMapper.toPessoaResponse(pessoaService.update(id, request)));
//	}

	@DeleteMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		pessoaService.delete(id);
		return ResponseEntity.noContent().build();
	}

}
