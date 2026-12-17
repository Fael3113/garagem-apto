package dev.Rafael.GaragemAPTO.service;

import dev.Rafael.GaragemAPTO.controller.request.CarroRequest;
import dev.Rafael.GaragemAPTO.entity.Cargo;
import dev.Rafael.GaragemAPTO.entity.Carro;
import dev.Rafael.GaragemAPTO.entity.Pessoa;
import dev.Rafael.GaragemAPTO.entity.Vaga;
import dev.Rafael.GaragemAPTO.exceptions.ConflictException;
import dev.Rafael.GaragemAPTO.exceptions.ResourceNotFoundException;
import dev.Rafael.GaragemAPTO.mapper.CarroMapper;
import dev.Rafael.GaragemAPTO.repository.CarroRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class CarroService {

	private final CarroRepository carroRepository;
	private final PessoaService pessoaService;
	private final VagaService vagaService;

	@Transactional(readOnly = true)
	public List<Carro> findAll() {
		return carroRepository.findAll();
	}

	@Transactional(readOnly = true)
	public List<Carro> findMeu(Long userId) {
		Pessoa responsavel = pessoaService.buscarMeuPerfil(userId);
		return carroRepository.findByResponsavelId(responsavel.getId());
	}

	@Transactional(readOnly = true)
	public Carro findById(Long id, Long userId, Cargo cargo) {
		return buscarComAcesso(id, userId, cargo);
	}

	@Transactional(readOnly = true)
	public Carro findByPlaca(String placa) {
		return carroRepository.findByPlaca(placa)
				.orElseThrow(() -> new ResourceNotFoundException("Carro não encontrado"));
	}

	// ---------- ESCRITA ----------

	@Transactional
	public Carro save(Long userId, CarroRequest request) {
		Pessoa responsavel = pessoaService.buscarMeuPerfil(userId);
		validarResponsavelLivre(responsavel.getId());

		Vaga vaga = vagaService.findById(request.vagaId());
		validarVagaLivre(vaga.getId());

		if (carroRepository.existsByPlaca(request.placa())) {
			throw new ConflictException("Placa já cadastrada");
		}

		return carroRepository.save(CarroMapper.toCarro(request, responsavel, vaga));
	}

	@Transactional
	public Carro update(Long id, Long userId, Cargo cargo, CarroRequest request) {
		Carro carro = buscarComAcesso(id, userId, cargo);

		if (carroRepository.existsByPlacaAndIdNot(request.placa(), id)) {
			throw new ConflictException("Placa já cadastrada");
		}

		if (!isVagaAtual(carro, request.vagaId())) {
			Vaga vaga = vagaService.findById(request.vagaId());
			validarVagaLivre(vaga.getId());
			carro.setVaga(vaga);
		}

		carro.setModelo(request.modelo());
		carro.setPlaca(request.placa());
		return carroRepository.save(carro);
	}

	@Transactional
	public Carro transferirResponsavel(Long id, Long novoResponsavelId) {
		Carro carro = carroRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Carro não encontrado"));

		if (!isResponsavelAtual(carro, novoResponsavelId)) {
			Pessoa novo = pessoaService.findById(novoResponsavelId);
			validarResponsavelLivre(novo.getId());
			carro.setResponsavel(novo);
		}

		return carroRepository.save(carro);
	}

	@Transactional
	public void delete(Long id, Long userId, Cargo cargo) {
		carroRepository.delete(buscarComAcesso(id, userId, cargo));
	}

	// ---------- REGRAS ----------

	private Carro buscarComAcesso(Long id, Long userId, Cargo cargo) {
		Carro carro = carroRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Carro não encontrado"));

		if (cargo == Cargo.ADMIN) {
			return carro;
		}

		Pessoa dono = pessoaService.buscarMeuPerfil(userId);
		if (!carro.getResponsavel().getId().equals(dono.getId())) {
			throw new ResourceNotFoundException("Carro não encontrado");
		}
		return carro;
	}

	private void validarVagaLivre(Long vagaId) {
		if (carroRepository.existsByVagaId(vagaId)) {
			throw new ConflictException("Vaga ocupada");
		}
	}

	private void validarResponsavelLivre(Long responsavelId) {
		if (carroRepository.existsByResponsavelId(responsavelId)) {
			throw new ConflictException("Responsável já possui um carro");
		}
	}

	private boolean isVagaAtual(Carro carro, Long vagaId) {
		return carro.getVaga() != null && vagaId.equals(carro.getVaga().getId());
	}

	private boolean isResponsavelAtual(Carro carro, Long responsavelId) {
		return carro.getResponsavel() != null && responsavelId.equals(carro.getResponsavel().getId());
	}
}
