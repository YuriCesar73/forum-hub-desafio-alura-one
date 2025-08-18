package alura.forum.hub.yuri.domain.usuario;

public record UsuarioListagemDto(String nome, String email, String senha) {
	
	
	public UsuarioListagemDto(Usuario usuario) {
		this(usuario.getNome(), usuario.getLogin(), usuario.getSenha());
	}

	
	public UsuarioListagemDto(Usuario usuario, String senha) {
		this(usuario.getNome(), usuario.getLogin(), senha);
	}

}

