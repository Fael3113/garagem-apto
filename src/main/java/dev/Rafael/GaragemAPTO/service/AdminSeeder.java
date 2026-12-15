package dev.Rafael.GaragemAPTO.service;

import dev.Rafael.GaragemAPTO.entity.Cargo;
import dev.Rafael.GaragemAPTO.entity.User;
import dev.Rafael.GaragemAPTO.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AdminSeeder implements CommandLineRunner {

	private final UserRepository userRepository;
	private final PasswordEncoder passwordEncoder;

	@Value("${garagemAPTO.admin.username}")
	private String adminUsername;

	@Value("${garagemAPTO.admin.password}")
	private String adminPassword;

	@Override
	@Transactional
	public void run(String... args) {
		if (userRepository.existsByUsername(adminUsername)) {
			return;
		}

		User admin = User.builder()
				.username(adminUsername)
				.password(passwordEncoder.encode(adminPassword))
				.cargo(Cargo.ADMIN)
				.build();

		userRepository.save(admin);
	}

}
