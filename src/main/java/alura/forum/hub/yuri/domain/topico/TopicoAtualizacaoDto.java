// TopicoAtualizacaoDto.java
package alura.forum.hub.yuri.domain.topico;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonInclude.Include;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@JsonInclude(Include.NON_NULL)
public record TopicoAtualizacaoDto(
		@NotBlank String titulo,
		@NotBlank String mensagem,
		@NotBlank String nomeCurso,
		@NotNull Long autor
		) {}
