package br.com.gamelist.gamelist.repository;

// Importa a classe List para trabalhar com listas de jogos.
import java.util.List;

// Importa a classe que representa os jogos.
import br.com.gamelist.gamelist.model.Jogo;

// Importa a interface responsável pelas operações com o banco.
import org.springframework.data.jpa.repository.JpaRepository;

// identifica a interface pelo acesso do banco
public interface JogoRepository extends JpaRepository<Jogo, Long> {

    // p1 Busca por título 
    List<Jogo> findByTituloContainingIgnoreCase(String titulo);

    // p2 Filtra pelo nome
    List<Jogo> findByPlataforma(String plataforma);
    
    // p3 para filtar (quero jogar,jogando,concluido ou abandonado)
    List<Jogo> findByStatus(String status);

    //ultimo desafio
    List<Jogo> findAllByOrderByNotaDesc();

    
}
