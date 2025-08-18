package alura.forum.hub.yuri.domain.usuario;

import jakarta.validation.constraints.NotBlank;

public record UsernamePasswordAuthenticationTokenDto(@NotBlank String login, @NotBlank String senha) {

}
