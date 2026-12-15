package dev.Rafael.GaragemAPTO.controller;

import dev.Rafael.GaragemAPTO.controller.request.PessoaRequest;
import dev.Rafael.GaragemAPTO.controller.response.PessoaResponse;
import dev.Rafael.GaragemAPTO.docs.PessoaControllerDoc;
import dev.Rafael.GaragemAPTO.entity.Pessoa;
import dev.Rafael.GaragemAPTO.exceptions.ResourceNotFoundException;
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

	@GetMapping()
	public ResponseEntity<List<PessoaResponse>> findAll() {
		List<PessoaResponse> pessoas = pessoaService.findAll()
				.stream()
				.map(PessoaMapper::toPessoaResponse)
				.toList();
		return ResponseEntity.ok(pessoas);
	}

	@GetMapping("/{id}")
	public ResponseEntity<PessoaResponse> findById(@PathVariable Long id) {
		return pessoaService.findById(id)
				.map(pessoa -> ResponseEntity.ok(PessoaMapper.toPessoaResponse(pessoa)))
				.orElse(ResponseEntity.notFound().build());
	}

	@PostMapping()
	public ResponseEntity<PessoaResponse> save(@RequestBody PessoaRequest request) {
		Pessoa savedPessoa = pessoaService.save(PessoaMapper.toPessoa(request));
		return ResponseEntity.status(HttpStatus.CREATED).body(PessoaMapper.toPessoaResponse(savedPessoa));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		pessoaService.delete(id);
		return ResponseEntity.noContent().build();
	}

	@PutMapping("/{id}")
	public ResponseEntity<PessoaResponse> update(@PathVariable Long id, @RequestBody PessoaRequest request) {
		return pessoaService.update(id, request)
				.map(pessoa -> ResponseEntity.ok(PessoaMapper.toPessoaResponse(pessoa)))
				.orElseThrow(() -> new ResourceNotFoundException("Pessoa não encontrada"));
	}

	@GetMapping(value = "/search", params = "nome")
	public ResponseEntity<List<PessoaResponse>> findByNome(@RequestParam String nome) {
		List<PessoaResponse> pessoas = pessoaService.findByNome(nome)
				.stream()
				.map(PessoaMapper::toPessoaResponse)
				.toList();
		return ResponseEntity.ok(pessoas);
	}

	@PostMapping("/me")
	@PreAuthorize("hasRole('MORADOR')")
	public ResponseEntity<PessoaResponse> criarMeuPerfil(@AuthenticationPrincipal JWTUserData userData,
	                                                     @Valid @RequestBody PessoaRequest request) {
		Pessoa saved = pessoaService.criarMeuPerfil(userData.id(), PessoaMapper.toPessoa(request));
		return ResponseEntity.status(HttpStatus.CREATED).body(PessoaMapper.toPessoaResponse(saved));
	}
}
