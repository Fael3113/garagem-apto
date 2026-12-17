package dev.Rafael.GaragemAPTO.repository;

import dev.Rafael.GaragemAPTO.entity.Carro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CarroRepository extends JpaRepository<Carro, Long> {

	boolean existsByVagaId(Long vagaId);

	boolean existsByResponsavelId(Long pessoaId);

	boolean existsByPlaca(String placa);

	boolean existsByPlacaAndIdNot(String placa, Long id);

	List<Carro> findByResponsavelId(Long pessoaId);

	Optional<Carro> findByPlaca(String placa);


}
