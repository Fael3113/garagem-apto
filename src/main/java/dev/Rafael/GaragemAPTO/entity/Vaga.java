package dev.Rafael.GaragemAPTO.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "vaga",
		uniqueConstraints = @UniqueConstraint(name = "uk_vaga_numero_bloco", columnNames = {"numero", "bloco"}))
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Vaga {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, length = 10)
	private String numero;

	@Column(nullable = false, length = 10)
	private String bloco;

}
