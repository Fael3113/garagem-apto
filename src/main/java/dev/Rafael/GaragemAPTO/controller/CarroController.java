package dev.Rafael.GaragemAPTO.controller;

import dev.Rafael.GaragemAPTO.controller.request.CarroRequest;
import dev.Rafael.GaragemAPTO.controller.request.TransferirResponsavelRequest;
import dev.Rafael.GaragemAPTO.controller.response.CarroResponse;
import dev.Rafael.GaragemAPTO.controller.response.CarroResumoResponse;
import dev.Rafael.GaragemAPTO.docs.CarroControllerDoc;
import dev.Rafael.GaragemAPTO.entity.Carro;
import dev.Rafael.GaragemAPTO.exceptions.ResourceNotFoundException;
import dev.Rafael.GaragemAPTO.mapper.CarroMapper;
import dev.Rafael.GaragemAPTO.security.JWTUserData;
import dev.Rafael.GaragemAPTO.service.CarroService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/carro")
@RequiredArgsConstructor
public class CarroController implements CarroControllerDoc {

	private final CarroService carroService;

	// ---------- MORADOR ----------

	@PostMapping
	@PreAuthorize("hasRole('MORADOR')")
	public ResponseEntity<CarroResponse> save(@AuthenticationPrincipal JWTUserData userData,
	                                          @Valid @RequestBody CarroRequest request) {
		Carro saved = carroService.save(userData.id(), request);
		return ResponseEntity.status(HttpStatus.CREATED).body(CarroMapper.toCarroResponse(saved));
	}

	@GetMapping("/me")
	@PreAuthorize("hasRole('MORADOR')")
	public ResponseEntity<List<CarroResponse>> findMeu(@AuthenticationPrincipal JWTUserData userData) {
		return ResponseEntity.ok(carroService.findMeu(userData.id()).stream()
				.map(CarroMapper::toCarroResponse)
				.toList());
	}

	// ---------- ADMIN ----------

	@GetMapping
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<List<CarroResponse>> findAll() {
		return ResponseEntity.ok(carroService.findAll().stream()
				.map(CarroMapper::toCarroResponse)
				.toList());
	}

	@PutMapping("/{id}/responsavel")
	@PreAuthorize("hasRole('ADMIN')")
	public ResponseEntity<CarroResponse> transferirResponsavel(@PathVariable Long id,
	                                                           @Valid @RequestBody TransferirResponsavelRequest request) {
		Carro updated = carroService.transferirResponsavel(id, request.responsavelId());
		return ResponseEntity.ok(CarroMapper.toCarroResponse(updated));
	}

	// ---------- ADMIN OU DONO ----------

	@GetMapping("/{id}")
	@PreAuthorize("hasAnyRole('ADMIN','MORADOR')")
	public ResponseEntity<CarroResponse> findById(@AuthenticationPrincipal JWTUserData userData,
	                                              @PathVariable Long id) {
		Carro carro = carroService.findById(id, userData.id(), userData.cargo());
		return ResponseEntity.ok(CarroMapper.toCarroResponse(carro));
	}

	//Testar se como ficará a atribuição de ID do responsavel
	@PutMapping("/{id}")
	@PreAuthorize("hasAnyRole('ADMIN','MORADOR')")
	public ResponseEntity<CarroResponse> update(@AuthenticationPrincipal JWTUserData userData,
	                                            @PathVariable Long id,
	                                            @Valid @RequestBody CarroRequest request) {
		Carro updated = carroService.update(id, userData.id(), userData.cargo(), request);
		return ResponseEntity.ok(CarroMapper.toCarroResponse(updated));
	}

	//Testar cenário se MORADOR pode apagar carros de outros
	@DeleteMapping("/{id}")
	@PreAuthorize("hasAnyRole('ADMIN','MORADOR')")
	public ResponseEntity<Void> delete(@AuthenticationPrincipal JWTUserData userData,
	                                   @PathVariable Long id) {
		carroService.delete(id, userData.id(), userData.cargo());
		return ResponseEntity.noContent().build();
	}

	@GetMapping(value = "/placa", params = "placa")
	@PreAuthorize("hasAnyRole('ADMIN','MORADOR')")
	public ResponseEntity<CarroResumoResponse> findByPlaca(@RequestParam String placa) {
		return ResponseEntity.ok(CarroMapper.toCarroResumoResponse(carroService.findByPlaca(placa)));
	}
}
