package dev.Rafael.GaragemAPTO.service;

import dev.Rafael.GaragemAPTO.controller.request.CarroRequest;
import dev.Rafael.GaragemAPTO.entity.Carro;
import dev.Rafael.GaragemAPTO.entity.Pessoa;
import dev.Rafael.GaragemAPTO.entity.Vaga;
import dev.Rafael.GaragemAPTO.exceptions.ConflictException;
import dev.Rafael.GaragemAPTO.exceptions.ResourceNotFoundException;
import dev.Rafael.GaragemAPTO.mapper.CarroMapper;
import dev.Rafael.GaragemAPTO.repository.CarroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CarroService {

	private final CarroRepository carroRepository;
	private final PessoaService pessoaService;
	private final VagaService vagaService;

	public List<Carro> findAll() {
		return carroRepository.findAll();
	}

	public Optional<Carro> findById(Long id) {
		return Optional.of(carroRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Carro not found")));
	}

	public Carro save(CarroRequest request) {
		Pessoa responsavel = pessoaService.findById(request.responsavelId())
				.orElseThrow(() -> new ResourceNotFoundException("Pessoa not found"));

		validarResponsavelLivre(responsavel.getId());

		Vaga vaga = vagaService.findById(request.vagaId())
				.orElseThrow(() -> new ResourceNotFoundException("Vaga not found"));

		validarVagaLivre(vaga.getId());

		Carro carro = CarroMapper.toCarro(request, responsavel, vaga);

		return carroRepository.save(carro);
	}

	public void delete(Long id) {
		carroRepository.deleteById(id);
	}

	public Optional<Carro> update(Long id, CarroRequest request) {
		return carroRepository.findById(id)
				.map(carro -> {
					if (request.responsavelId() != null && !isResponsavelAtual(carro, request.responsavelId())) {
						Pessoa responsavel = pessoaService.findById(request.responsavelId())
							.orElseThrow(() -> new ResourceNotFoundException("Pessoa not found"));
						validarResponsavelLivre(responsavel.getId());
						carro.setResponsavel(responsavel);
					}

					if (request.vagaId() != null && !isVagaAtual(carro, request.vagaId())) {
						Vaga vaga = vagaService.findById(request.vagaId())
							.orElseThrow(() -> new ResourceNotFoundException("Vaga not found"));
						validarVagaLivre(vaga.getId());
						carro.setVaga(vaga);
					}

					carro.setModelo(request.modelo());
					carro.setPlaca(request.placa());

					return carroRepository.save(carro);
				});
	}

	public void validarVagaLivre(Long vagaId) {
		if (carroRepository.existsByVagaId(vagaId)) {
			throw new ConflictException("Vaga occupied");
		}
	}

	public boolean isVagaAtual(Carro carro, Long vagaId) {
		return carro.getVaga() != null && vagaId.equals(carro.getVaga().getId());
	}

	public void validarResponsavelLivre(Long responsavelId) {
		if (carroRepository.existsByResponsavelId(responsavelId)){
			throw new ConflictException("Responsavel occupied");
		}
	}

	public boolean isResponsavelAtual(Carro carro, Long responsavelId) {
		return carro.getResponsavel() != null && responsavelId.equals(carro.getResponsavel().getId());
	}
}
