package alura.forum.hub.yuri.domain.topico;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import alura.forum.hub.yuri.domain.exception.RecursoNaoEncontradoException;
import alura.forum.hub.yuri.domain.exception.RegraNegocioException;
import alura.forum.hub.yuri.domain.usuario.Usuario;
import alura.forum.hub.yuri.domain.usuario.UsuarioRepository;
import jakarta.transaction.Transactional;

@Service
public class TopicoService {

	@Autowired
	private UsuarioRepository usuarioRepository;

	@Autowired
	private TopicoRepository topicoRepository;

	@Transactional
	public Topico salvar(TopicoCadastroDto novoTopico) {

		if (topicoRepository.existsByTituloAndMensagem(novoTopico.titulo(), novoTopico.mensagem())) {
			throw new IllegalArgumentException("Já existe um tópico com este título e mensagem");
		}

		Usuario autor = this.usuarioRepository.getReferenceById(novoTopico.autor());
		Topico topico = new Topico(novoTopico, autor);

		this.topicoRepository.save(topico);
		return topico;

	}

	@Transactional
	public TopicoListagemDto atualizar(Long idTopico, TopicoAtualizacaoDto dto) {
		Topico topico = topicoRepository.findById(idTopico)
				.orElseThrow(() -> new RecursoNaoEncontradoException("Tópico não encontrado"));

		// Verifica duplicidade título+mensagem
		boolean existeDuplicado = topicoRepository
				.existsByTituloAndMensagemAndIdNot(dto.titulo().trim(), dto.mensagem().trim(), idTopico);
		if (existeDuplicado) {
			throw new RegraNegocioException("Já existe um tópico com este título e mensagem");
		}

		// Atualiza todos os campos obrigatórios
		topico.setTitulo(dto.titulo().trim());
		topico.setMensagem(dto.mensagem().trim());
		topico.setNomeCurso(dto.nomeCurso().trim());

		Usuario autor = usuarioRepository.findById(dto.autor())
				.orElseThrow(() -> new RecursoNaoEncontradoException("Autor não encontrado"));
		topico.setAutor(autor);

		return new TopicoListagemDto(topico);
	}
	
	public void excluir(Long id) {
	    Topico topico = this.topicoRepository.findById(id)
	            .orElseThrow(() -> new RecursoNaoEncontradoException("Tópico não encontrado"));

	    this.topicoRepository.delete(topico);
	}

}
