package br.com.fatecmaua.projeto_musica.control;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import br.com.fatecmaua.projeto_musica.model.Musica;
import br.com.fatecmaua.projeto_musica.repository.MusicaRepository;

@RestController
@RequestMapping("/musicas")
public class MusicaController {

	@Autowired
	private MusicaRepository repM;
	
	@GetMapping(value = "/todas")
	public List<Musica> retornarTodasMusicas(){
		return repM.findAll();
	}
	
	@GetMapping(value = "/{id}")
	public Musica retornarMusicaPorID
	(@PathVariable Long id) {
		
		Optional<Musica> op = repM.findById(id);
		
		if(op.isPresent()) {
			return op.get();
		} else {
			throw new 
			ResponseStatusException
			(HttpStatus.NOT_FOUND);
		}
	}
	
	@PostMapping(value = "/nova")
	public Musica inserirMusica
	(@RequestBody Musica musica) {
		repM.save(musica);
		return musica;
	}
	
	@PutMapping(value = "/atualizar/{id}")
	public Musica 
	atualizarMusica(@PathVariable Long id,
			@RequestBody Musica musica) {
		
		Optional<Musica> op = repM.findById(id);
		
		if(op.isPresent()) {
			Musica musica_banco = op.get();
			musica_banco.transferirMusica(musica);
			repM.save(musica_banco);
			return musica_banco;		
		} else {
			throw new 
			ResponseStatusException
			(HttpStatus.NOT_FOUND);
		}	
	}
	
	
	
	
	
}
