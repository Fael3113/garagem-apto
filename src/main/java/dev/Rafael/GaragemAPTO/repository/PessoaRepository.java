package dev.Rafael.GaragemAPTO.repository;

import dev.Rafael.GaragemAPTO.entity.Pessoa;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PessoaRepository extends JpaRepository<Pessoa, Long> {

	List<Pessoa> findByNomeContainingIgnoreCase(String nome);

	boolean existsByCpf(String cpf);

	boolean existsByEmail(String email);

}
