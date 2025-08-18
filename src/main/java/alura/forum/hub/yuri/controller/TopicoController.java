package alura.forum.hub.yuri.controller;


import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

import alura.forum.hub.yuri.domain.topico.Topico;
import alura.forum.hub.yuri.domain.topico.TopicoAtualizacaoDto;
import alura.forum.hub.yuri.domain.topico.TopicoCadastroDto;
import alura.forum.hub.yuri.domain.topico.TopicoListagemDto;
import alura.forum.hub.yuri.domain.topico.TopicoRepository;
import alura.forum.hub.yuri.domain.topico.TopicoService;
import jakarta.validation.Valid; 

@RestController
@RequestMapping("/topicos")
public class TopicoController {

	@Autowired
	private TopicoRepository topicoRepository;
	
	@Autowired
	private TopicoService topicoService;
	
	@PostMapping
	public ResponseEntity<TopicoListagemDto> cadastrar(@RequestBody @Valid TopicoCadastroDto novoTopico, UriComponentsBuilder uriBuilder) {
		Topico topico = this.topicoService.salvar(novoTopico);
		
		var uri = uriBuilder.path("/topicos/{id}").buildAndExpand(topico.getId()).toUri();
        return ResponseEntity.created(uri).body(new TopicoListagemDto(topico));
	}

	@GetMapping
	public ResponseEntity<Page<TopicoListagemDto>> listar(@PageableDefault(size = 10, sort = {"dataCriacao"}, direction = Sort.Direction.ASC) Pageable paginacao){
		var page = this.topicoRepository.findAll(paginacao).map(TopicoListagemDto::new);
        return ResponseEntity.ok(page);
	}
	
	
	@DeleteMapping("/{id}")
	public ResponseEntity<?> excluir(@PathVariable Long id){
	    topicoService.excluir(id);
	    return ResponseEntity.noContent().build();
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<TopicoListagemDto> atualizar(@PathVariable Long id, @Valid @RequestBody TopicoAtualizacaoDto topicoAtualizado) {
		   TopicoListagemDto dto = topicoService.atualizar(id, topicoAtualizado);
		    return ResponseEntity.ok(dto);
	}
	
	
	@GetMapping("/{id}")
	public ResponseEntity<TopicoListagemDto> detalhar(@PathVariable Long id){
		 return topicoRepository.findById(id)
		            .map(topico -> ResponseEntity.ok(new TopicoListagemDto(topico)))
		            .orElseGet(() -> ResponseEntity.notFound().build());
	}
}
