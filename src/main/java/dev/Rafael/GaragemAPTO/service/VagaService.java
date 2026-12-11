package dev.Rafael.GaragemAPTO.service;

import dev.Rafael.GaragemAPTO.controller.request.VagaRequest;
import dev.Rafael.GaragemAPTO.entity.Vaga;
import dev.Rafael.GaragemAPTO.exceptions.ResourceNotFoundException;
import dev.Rafael.GaragemAPTO.repository.VagaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class VagaService {

	private final VagaRepository vagaRepository;

	public List<Vaga> findAll() {
		return vagaRepository.findAll();
	}

	public Optional<Vaga> findById(Long id) {
		return Optional.of(vagaRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Vaga not found")));
	}

	public Vaga save(Vaga vagaRequest) {
		return vagaRepository.save(vagaRequest);
	}

	public void delete(Long id) {
		vagaRepository.deleteById(id);
	}

	public Optional<Vaga> update(Long id, VagaRequest request) {
		Optional<Vaga> optionalVaga = vagaRepository.findById(id);
		if (optionalVaga.isPresent()) {
			Vaga vaga = optionalVaga.get();
			vaga.setBloco(request.bloco());
			vaga.setNumero(request.numero());

			vagaRepository.save(vaga);
			return Optional.of(vaga);
		}
		return Optional.empty();
	}

}
