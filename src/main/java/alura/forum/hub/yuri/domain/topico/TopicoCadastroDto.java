package alura.forum.hub.yuri.domain.topico;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public record TopicoCadastroDto(@NotBlank String titulo, @NotBlank String mensagem, @NotBlank String nomeCurso, @NotNull @Positive Long autor) {

}
