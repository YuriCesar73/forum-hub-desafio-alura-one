package alura.forum.hub.yuri.domain.topico;

import java.time.LocalDateTime;

public record TopicoListagemDto(Long id, String titulo, String mensagem, LocalDateTime dataCriacao, String autor, String status, String curso) {
	
	public TopicoListagemDto(Topico topico){
		this(topico.getId(), topico.getTitulo(), topico.getMensagem(), topico.getDataCriacao(), topico.getAutor().getNome(), topico.getAtivo() == true ? "ABERTO": "FECHADO", topico.getNomeCurso());
	}

}
