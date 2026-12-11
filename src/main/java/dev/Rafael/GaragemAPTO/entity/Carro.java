package dev.Rafael.GaragemAPTO.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "carro")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Carro {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(length = 100, nullable = false)
	private String modelo;

	@Column(length = 50, nullable = false, unique = true)
	private String placa;

	@OneToOne(fetch = FetchType.LAZY, optional = false)
	@JoinColumn(name = "responsavel_id", nullable = false, unique = true)
	private Pessoa responsavel;

	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "vaga_id", nullable = false, unique = true)
	private Vaga vaga;
}
