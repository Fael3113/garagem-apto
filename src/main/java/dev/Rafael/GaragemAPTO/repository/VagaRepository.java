package dev.Rafael.GaragemAPTO.repository;

import dev.Rafael.GaragemAPTO.entity.Vaga;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VagaRepository extends JpaRepository<Vaga, Long> {

	boolean existsByNumeroAndBloco(String numero, String bloco);

	boolean existsByNumeroAndBlocoAndIdNot(String numero, String bloco, Long id);

}
