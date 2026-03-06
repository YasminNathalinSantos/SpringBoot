package br.com.fiap.projeto_musica.control;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import br.com.fiap.projeto_musica.model.Musica;
import br.com.fiap.projeto_musica.repository.MusicaRepository;

@RestController
@RequestMapping(value = "/musicas")
public class MusicaController {

	@Autowired
	private MusicaRepository repM;

	
	//retornar todas 
	@GetMapping(value = "/todas")
	public List<Musica> retornarTodasMusicas() {
		return repM.findAll();
	}

	
	//retornar por id
	@GetMapping(value = "/{id}")
	public Musica retornarPorId(@PathVariable Long id) {

		Optional<Musica> op = repM.findById(id);

		if (op.isPresent()) {
			return op.get();

		} else {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND);
		}
	}

	
	//inserir 
	@PostMapping(value = "/inserir")
	public Musica inserirUmaMusica(@RequestBody Musica musica) {
		repM.save(musica);
		return musica;

	}
	
	// deletar 
	@DeleteMapping(value="/{id}")
	public Musica removerMusica(@PathVariable Long id) {
		Optional<Musica> op = repM.findById(id);
		if (op.isPresent()) {
			repM.delete(op.get());
			return op.get();

		} else {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND);
		}
		
		
	}
	
	
	@PutMapping(value="/{id}")
	public Musica atualizarMusica(@PathVariable Long id, @RequestBody Musica musica) {
		Optional<Musica> op = repM.findById(id);
		if (op.isPresent()) {
			Musica musica_banco = op.get();
			musica_banco.tranferirMusica(musica);
			repM.save(musica_banco);
			return musica_banco;
			

		} else {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND);
		}
	}
		
		
		//retornar por duração maior que x
		@GetMapping(value = "/duracao")
		public List<Musica> retornarPorDuracao(@RequestParam Double x) {
			
			List<Musica> todas = repM.findAll();
			List<Musica> validas = new ArrayList<Musica>();
			
			for (Musica musica : todas) {
				if(musica.getDuracao() >= x) {
					validas.add(musica);
				}
				
			}
			return validas;
		}
			
			//retornar por data maios que x
			@GetMapping(value = "/data")
			public List<Musica> retornarPorData(@RequestParam LocalDate x) {
				
				List<Musica> todas = repM.findAll();
				List<Musica> validas = new ArrayList<Musica>();
				
				for (Musica musica : todas) {
					if(musica.getData_lancamento().isBefore(x) || musica.getData_lancamento().isEqual(x)) {
						validas.add(musica);
					}
					
				}
				return validas;
			
			}
		
		

}
