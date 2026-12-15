package dev.Rafael.GaragemAPTO.service;

import dev.Rafael.GaragemAPTO.entity.Cargo;
import dev.Rafael.GaragemAPTO.entity.User;
import dev.Rafael.GaragemAPTO.exceptions.ConflictException;
import dev.Rafael.GaragemAPTO.exceptions.ResourceNotFoundException;
import dev.Rafael.GaragemAPTO.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserService {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;

	@Transactional
	public User save(User user) {
		if (userRepository.existsByUsername(user.getUsername())) {
			throw new ConflictException("Username already exists");
		}

		user.setPassword(passwordEncoder.encode(user.getPassword()));
		user.setCargo(Cargo.MORADOR);

		return userRepository.save(user);
	}

	@Transactional(readOnly = true)
	public User findByUsername(String username) {
		return userRepository.findByUsername(username)
				.orElseThrow(() -> new ResourceNotFoundException("Usuario não encontrado"));
	}

}
