package alura.forum.hub.yuri.domain.topico;

import java.time.LocalDateTime;

import alura.forum.hub.yuri.domain.usuario.Usuario;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Table(name = "topicos")
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@EqualsAndHashCode(of = "id")
public class Topico {
	

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
	
    private String titulo;
    
    private String mensagem;
    
    private String nomeCurso;
    
    private LocalDateTime dataCriacao;
    
    private Boolean ativo;
    
    @ManyToOne
    @JoinColumn(name = "autor_id", nullable = false) // cria a FK
    private Usuario autor;
    
    public Topico(TopicoCadastroDto topico) {
    	this.titulo = topico.titulo().trim();
    	this.mensagem = topico.mensagem().trim();
    	this.nomeCurso = topico.nomeCurso();
    	this.dataCriacao = LocalDateTime.now();
    	this.ativo = true;
    }
    
    public Topico(TopicoCadastroDto topico, Usuario autor) {
    	this.titulo = topico.titulo().trim();
    	this.mensagem = topico.mensagem().trim();
    	this.nomeCurso = topico.nomeCurso();
    	this.dataCriacao = LocalDateTime.now();
    	this.ativo = true;
    	this.autor = autor;
    }
    
    public void desativar() {
    	this.ativo = false;
    }
}
