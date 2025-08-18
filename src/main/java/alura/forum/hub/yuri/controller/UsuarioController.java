package alura.forum.hub.yuri.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import alura.forum.hub.yuri.domain.usuario.Usuario;
import alura.forum.hub.yuri.domain.usuario.UsuarioCadastroDto;
import alura.forum.hub.yuri.domain.usuario.UsuarioListagemDto;
import alura.forum.hub.yuri.domain.usuario.UsuarioRepository;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {
	
	@Autowired
	private UsuarioRepository usuarioRepository;
	
	@Autowired
    private PasswordEncoder bCryptPasswordEncoder;
	
	@PostMapping
	public ResponseEntity<UsuarioListagemDto> cadastrar(@RequestBody @Valid UsuarioCadastroDto usuarioNovo, UriComponentsBuilder uriBuilder) {
		
		String senhaEncriptada = this.bCryptPasswordEncoder.encode(usuarioNovo.senha());
		
		Usuario usuario = new Usuario(usuarioNovo, senhaEncriptada);
		this.usuarioRepository.save(usuario);
		
		var uri = uriBuilder.path("/usuarios/{id}").buildAndExpand(usuario.getId()).toUri();
        return ResponseEntity.created(uri).body(new UsuarioListagemDto(usuario, usuarioNovo.senha()));
	}

}
