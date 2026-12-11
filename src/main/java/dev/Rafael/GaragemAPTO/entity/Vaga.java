package dev.Rafael.GaragemAPTO.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "vaga")
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Vaga {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, unique = true)
	private String numero;

	@Column(length = 10)
	private String bloco;

}
