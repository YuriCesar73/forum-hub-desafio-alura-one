package alura.forum.hub.yuri.domain.usuario;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import alura.forum.hub.yuri.domain.exception.RegraNegocioException;

@Service
public class UsuarioService {

	@Autowired
	private UsuarioRepository usuarioRepository;
	
	@Autowired
    private PasswordEncoder bCryptPasswordEncoder;
	
	
	public Usuario cadastrar(UsuarioCadastroDto usuarioNovo) {
		
		if(this.usuarioRepository.existsByLogin(usuarioNovo.email())) {
			throw new RegraNegocioException("Usuário já cadastrado com esse email");
		}
		
		
		String senhaEncriptada = this.bCryptPasswordEncoder.encode(usuarioNovo.senha());
		
		Usuario usuario = new Usuario(usuarioNovo, senhaEncriptada);
		this.usuarioRepository.save(usuario);

		return usuario;
	}
}
