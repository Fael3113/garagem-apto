package dev.Rafael.GaragemAPTO.controller;

import dev.Rafael.GaragemAPTO.controller.request.CarroRequest;
import dev.Rafael.GaragemAPTO.controller.response.CarroResponse;
import dev.Rafael.GaragemAPTO.docs.CarroControllerDoc;
import dev.Rafael.GaragemAPTO.entity.Carro;
import dev.Rafael.GaragemAPTO.exceptions.ResourceNotFoundException;
import dev.Rafael.GaragemAPTO.mapper.CarroMapper;
import dev.Rafael.GaragemAPTO.service.CarroService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/carro")
@RequiredArgsConstructor
public class CarroController implements CarroControllerDoc {

	private final CarroService carroService;

	@GetMapping()
	public ResponseEntity<List<CarroResponse>> findAll() {
		List<CarroResponse> carros = carroService.findAll()
				.stream()
				.map(CarroMapper::toCarroResponse)
				.toList();
		return ResponseEntity.ok(carros);
	}

	@GetMapping("/{id}")
	public ResponseEntity<CarroResponse> findById(@PathVariable Long id) {
		return carroService.findById(id)
				.map(carro -> ResponseEntity.ok(CarroMapper.toCarroResponse(carro)))
				.orElse(ResponseEntity.notFound().build());
	}

	@PostMapping()
	public ResponseEntity<CarroResponse> save(@RequestBody CarroRequest request) {
		Carro savedCarro = carroService.save(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(CarroMapper.toCarroResponse(savedCarro));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable Long id) {
		carroService.delete(id);
		return ResponseEntity.noContent().build();
	}

	@PutMapping("/{id}")
	public ResponseEntity<CarroResponse> update(@PathVariable Long id, @RequestBody CarroRequest request) {
		return carroService.update(id, request)
				.map(carro -> ResponseEntity.ok(CarroMapper.toCarroResponse(carro)))
				.orElseThrow(() -> new ResourceNotFoundException("Carro não encontrado"));
	}
}
