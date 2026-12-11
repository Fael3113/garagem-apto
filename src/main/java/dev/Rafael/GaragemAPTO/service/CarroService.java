package dev.Rafael.GaragemAPTO.service;

import dev.Rafael.GaragemAPTO.controller.request.CarroRequest;
import dev.Rafael.GaragemAPTO.entity.Carro;
import dev.Rafael.GaragemAPTO.entity.Pessoa;
import dev.Rafael.GaragemAPTO.entity.Vaga;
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

		Vaga vaga = vagaService.findById(request.vagaId())
				.orElseThrow(() -> new ResourceNotFoundException("Vaga not found"));

		Carro carro = CarroMapper.toCarro(request, responsavel, vaga);

		return carroRepository.save(carro);
	}

	public void delete(Long id) {
		carroRepository.deleteById(id);
	}

	public Optional<Carro> update(Long id, CarroRequest request) {
		return carroRepository.findById(id)
				.map(carro -> {
					Pessoa responsavel = pessoaService.findById(request.responsavelId())
							.orElseThrow(() -> new ResourceNotFoundException("Pessoa not found"));
					carro.setModelo(request.modelo());
					carro.setPlaca(request.placa());
					carro.setResponsavel(responsavel);

					return carroRepository.save(carro);
				});
	}
}
