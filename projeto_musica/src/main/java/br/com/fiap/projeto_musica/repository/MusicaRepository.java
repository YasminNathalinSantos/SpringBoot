package br.com.fiap.projeto_musica.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.fiap.projeto_musica.model.Musica;

public interface MusicaRepository extends JpaRepository<Musica,Long>{

}
