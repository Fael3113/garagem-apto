package dev.Rafael.GaragemAPTO.service;

import dev.Rafael.GaragemAPTO.controller.request.PessoaPerfilRequest;
import dev.Rafael.GaragemAPTO.controller.request.PessoaRequest;
import dev.Rafael.GaragemAPTO.entity.Pessoa;
import dev.Rafael.GaragemAPTO.entity.User;
import dev.Rafael.GaragemAPTO.exceptions.ConflictException;
import dev.Rafael.GaragemAPTO.exceptions.ResourceNotFoundException;
import dev.Rafael.GaragemAPTO.repository.CarroRepository;
import dev.Rafael.GaragemAPTO.repository.PessoaRepository;
import dev.Rafael.GaragemAPTO.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PessoaService {

	private final PessoaRepository pessoaRepository;
	private final UserRepository userRepository;
	private final CarroRepository carroRepository;

	//MORADOR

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

	@Transactional(readOnly = true)
	public Pessoa buscarMeuPerfil(Long userId) {
		return pessoaDoUsuario(userId);
	}

	@Transactional
	public Pessoa atualizarMeuPerfil(Long userId, PessoaPerfilRequest request) {
		Pessoa pessoa = pessoaDoUsuario(userId);

		if (pessoaRepository.existsByEmailAndIdNot(request.email(), pessoa.getId())) {
			throw new ConflictException("Email já cadastrado");
		}

		pessoa.setEmail(request.email());
		return pessoaRepository.save(pessoa);
	}

	private Pessoa pessoaDoUsuario(Long userId) {
		User user = userRepository.findById(userId)
				.orElseThrow(() -> new ResourceNotFoundException("Usuário não encontrado"));
		if (user.getPessoa() == null) {
			throw new ConflictException("Complete seu cadastro primeiro");
		}
		return user.getPessoa();
	}

	//ADMIN

	@Transactional(readOnly = true)
	public List<Pessoa> findAll() {
		return pessoaRepository.findAll();
	}

	@Transactional(readOnly = true)
	public Pessoa findById(Long id) {
		return pessoaRepository.findById(id)
				.orElseThrow(() -> new ResourceNotFoundException("Pessoa not found"));
	}

	@Transactional(readOnly = true)
	public List<Pessoa> findByNome(String nome) {
		List<Pessoa> pessoas = pessoaRepository.findByNomeContainingIgnoreCase(nome);
		if (pessoas.isEmpty()) {
			throw new ResourceNotFoundException("Pessoa not found");
		}
		return pessoas;
	}

//	@Transactional
//	public Pessoa update(Long id, PessoaRequest request) {
//		Pessoa pessoa = findById(id);
//
//		if (pessoaRepository.existsByCpfAndIdNot(request.cpf(), id)) {
//			throw new ConflictException("CPF já cadastrado");
//		}
//		if (pessoaRepository.existsByEmailAndIdNot(request.email(), id)) {
//			throw new ConflictException("Email já cadastrado");
//		}
//
//		pessoa.setNome(request.nome());
//		pessoa.setCpf(request.cpf());
//		pessoa.setEmail(request.email());
//		pessoa.setApartamento(request.apartamento());
//		return pessoaRepository.save(pessoa);
//	}

	@Transactional
	public void delete(Long id) {
		Pessoa pessoa = findById(id);

		if (carroRepository.existsByResponsavelId(id)) {
			throw new ConflictException("Pessoa possui carros vinculados. Remova os carros antes.");
		}

		// desvincula do usuário antes, senão a FK users.pessoa_id impede o delete
		userRepository.findByPessoaId(id).ifPresent(user -> {
			user.setPessoa(null);
			userRepository.saveAndFlush(user);
		});

		pessoaRepository.delete(pessoa);
	}

}
