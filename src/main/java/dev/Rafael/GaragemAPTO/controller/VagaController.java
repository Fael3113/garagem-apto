package dev.Rafael.GaragemAPTO.controller;

import dev.Rafael.GaragemAPTO.controller.request.VagaRequest;
import dev.Rafael.GaragemAPTO.controller.response.VagaResponse;
import dev.Rafael.GaragemAPTO.docs.VagaControllerDoc;
import dev.Rafael.GaragemAPTO.entity.Vaga;
import dev.Rafael.GaragemAPTO.exceptions.ResourceNotFoundException;
import dev.Rafael.GaragemAPTO.mapper.VagaMapper;
import dev.Rafael.GaragemAPTO.service.VagaService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/vaga")
public class VagaController implements VagaControllerDoc {

	private final VagaService vagaService;

	@GetMapping()
	public ResponseEntity<List<VagaResponse>> findAll() {
		List<VagaResponse> vagas = vagaService.findAll()
				.stream()
				.map(VagaMapper::toVagaResponse)
				.toList();
		return ResponseEntity.ok(vagas);
	}

	@GetMapping("/{id}")
	public ResponseEntity<VagaResponse> findById(@PathVariable Long id) {
		return ResponseEntity.ok(VagaMapper.toVagaResponse(vagaService.findById(id)));
	}

	@PostMapping()
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<VagaResponse> save(@RequestBody VagaRequest request) {
		Vaga savedVaga = vagaService.save(VagaMapper.toVaga(request));
		return ResponseEntity.status(HttpStatus.CREATED).body(VagaMapper.toVagaResponse(savedVaga));
	}

	@DeleteMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		vagaService.delete(id);
		return ResponseEntity.noContent().build();
	}

	@PutMapping("/{id}")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<VagaResponse> update(@PathVariable Long id, @RequestBody VagaRequest request) {
		vagaService.delete(id);
		return ResponseEntity.notFound().build();
	}
}
