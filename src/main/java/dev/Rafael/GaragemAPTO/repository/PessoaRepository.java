package dev.Rafael.GaragemAPTO.repository;

import dev.Rafael.GaragemAPTO.entity.Pessoa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PessoaRepository extends JpaRepository<Pessoa, Long> {

	List<Pessoa> findByNomeContainingIgnoreCase(String nome);

	boolean existsByCpf(String cpf);

	boolean existsByEmail(String email);

	boolean existsByVagaId(Long vagaId);

	boolean existsByCpfAndIdNot(String cpf, Long id);

	boolean existsByEmailAndIdNot(String email, Long id);
}
