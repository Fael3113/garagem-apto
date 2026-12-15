package dev.Rafael.GaragemAPTO.service;

import dev.Rafael.GaragemAPTO.controller.request.PessoaRequest;
import dev.Rafael.GaragemAPTO.entity.Pessoa;
import dev.Rafael.GaragemAPTO.entity.User;
import dev.Rafael.GaragemAPTO.exceptions.ConflictException;
import dev.Rafael.GaragemAPTO.exceptions.ResourceNotFoundException;
import dev.Rafael.GaragemAPTO.repository.PessoaRepository;
import dev.Rafael.GaragemAPTO.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class PessoaService {

	private final PessoaRepository pessoaRepository;
	private final UserRepository userRepository;

	public List<Pessoa> findAll() {
		return pessoaRepository.findAll();
	}

	public Optional<Pessoa> findById(Long id) {
		return Optional.of(pessoaRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Pessoa not found")));
	}

	public Pessoa save(Pessoa pessoa) {
		return pessoaRepository.save(pessoa);
	}

	public void delete(Long id) {
		pessoaRepository.deleteById(id);
	}

	public Optional<Pessoa> update(Long id, PessoaRequest request) {
		Optional<Pessoa> optionalPessoa = pessoaRepository.findById(id);
		if (optionalPessoa.isPresent()) {
			Pessoa pessoa = optionalPessoa.get();
			pessoa.setNome(request.nome());
			pessoa.setEmail(request.email());
			pessoa.setCpf(request.cpf());
			pessoa.setApartamento(request.apartamento());

			pessoaRepository.save(pessoa);
			return Optional.of(pessoa);
		}
		return Optional.empty();
	}

	public List<Pessoa> findByNome(String nome) {
		List<Pessoa> pessoas = pessoaRepository.findByNomeContainingIgnoreCase(nome);
		if (pessoas.isEmpty()) {
			throw new ResourceNotFoundException("Pessoa not found");
		}
		return pessoas;
	}

	@Transactional
	public Pessoa criarMeuPerfil(Long userId, Pessoa pessoa) {
		User user = userRepository.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado"));

		if (user.getPessoa() != null) {
			throw new ConflictException("Perfil já cadastrado");
		}
		if (pessoaRepository.existsByCpf(pessoa.getCpf())) {
			throw new ConflictException("CPF já cadastrado");
		}
		if (pessoaRepository.existsByEmail(pessoa.getEmail())) {
			throw new ConflictException("Email já cadastrado");
		}

		Pessoa saved = pessoaRepository.save(pessoa);
		user.setPessoa(saved);
		userRepository.save(user);

		return saved;
	}
}
