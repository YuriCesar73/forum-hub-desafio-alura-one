package alura.forum.hub.yuri.domain.topico;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TopicoRepository extends JpaRepository<Topico, Long>{
	
	Page<Topico> findAll(Pageable paginacao);
	
    boolean existsByTituloAndMensagem(String titulo, String mensagem);
    
    boolean existsByTituloAndMensagemAndIdNot(String titulo, String mensagem, Long id);
}
