package dev.Rafael.GaragemAPTO.repository;

import dev.Rafael.GaragemAPTO.entity.Carro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarroRepository extends JpaRepository<Carro, Long> {

	Boolean existsByVagaId(Long vagaId);

	Boolean existsByResponsavelId(Long responsavelId);

}
