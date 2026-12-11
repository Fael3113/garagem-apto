package dev.Rafael.GaragemAPTO.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "pessoa")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Pessoa {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(length = 100, nullable = false)
	private String nome;

	@Column(length = 50, nullable = false, unique = true)
	private String cpf;

	@Column(length = 100, nullable = false, unique = true)
	private String email;

	@Column(length = 50, nullable = false, unique = true)
	private String apartamento;
}
