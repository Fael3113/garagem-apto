package dev.Rafael.GaragemAPTO.repository;

import dev.Rafael.GaragemAPTO.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

	Optional<User> findByUsername(String username);

	boolean existsByUsername(String username);

	Optional<User> findByPessoaId(Long pessoaId);

}
