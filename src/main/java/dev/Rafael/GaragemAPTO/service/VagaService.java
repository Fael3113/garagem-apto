package dev.Rafael.GaragemAPTO.service;

import dev.Rafael.GaragemAPTO.controller.request.VagaRequest;
import dev.Rafael.GaragemAPTO.entity.Vaga;
import dev.Rafael.GaragemAPTO.exceptions.ConflictException;
import dev.Rafael.GaragemAPTO.exceptions.ResourceNotFoundException;
import dev.Rafael.GaragemAPTO.repository.CarroRepository;
import dev.Rafael.GaragemAPTO.repository.VagaRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class VagaService {

	private final VagaRepository vagaRepository;
	private final CarroRepository carroRepository;

	@Transactional(readOnly = true)
	public List<Vaga> findAll() {
		return vagaRepository.findAll();
	}

	@Transactional(readOnly = true)
	public Vaga findById(Long id) {
		return vagaRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Vaga não encontrada"));
	}

	@Transactional
	public Vaga save(Vaga vaga) {
		if (vagaRepository.existsByNumeroAndBloco(vaga.getNumero(), vaga.getBloco())) {
			throw new ConflictException("Já existe uma vaga com esse número neste bloco");
		}
		return vagaRepository.save(vaga);
	}

	@Transactional
	public Vaga update(Long id, VagaRequest request) {
		Vaga vaga = findById(id);

		if (vagaRepository.existsByNumeroAndBlocoAndIdNot(request.numero(), request.bloco(), id)) {
			throw new ConflictException("Já existe uma vaga com esse número neste bloco");
		}

		vaga.setNumero(request.numero());
		vaga.setBloco(request.bloco());
		return vagaRepository.save(vaga);
	}

	@Transactional
	public void delete(Long id) {
		Vaga vaga = findById(id);

		if (carroRepository.existsByVagaId(id)) {
			throw new ConflictException("Vaga possui carro vinculado. Remova o vínculo antes.");
		}

		vagaRepository.delete(vaga);
	}
}
