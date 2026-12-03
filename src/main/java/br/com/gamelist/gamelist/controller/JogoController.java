package br.com.gamelist.gamelist.controller; 

 

// Importa a classe que representa os jogos. 

import br.com.gamelist.gamelist.model.Jogo; 

 

// Importa o repositório responsável pelo acesso ao banco. 

import br.com.gamelist.gamelist.repository.JogoRepository; 

 

// Importa as ferramentas do Spring MVC. 

import org.springframework.stereotype.Controller; 

import org.springframework.ui.Model; 

import org.springframework.web.bind.annotation.GetMapping; 

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PathVariable; 

import org.springframework.web.bind.annotation.ModelAttribute;

import java.util.List;

// Importa a injeção de dependência. 

import org.springframework.beans.factory.annotation.Autowired; 

 

// @Controller informa ao Spring que esta classe controla
// as requisições e as páginas da aplicação.

@Controller 

public class JogoController { 

 

    //Liga esta classe ao banco de dados automaticamente para mexer nos jogos   

    @Autowired 

    private JogoRepository jogoRepository; 

 

    // Quando alguém entra na página inicial ("/"), manda direto para a tela "/jogos"  
    @GetMapping("/") 

    public String inicio() { 

        return "redirect:/jogos"; 

    } 

 

    // Define que o endereço "/jogos" serve para mostrar a lista de jogos 
    @GetMapping("/jogos")
public String listar(@RequestParam(required = false) String busca,
    @RequestParam(required = false) String plataforma,
    @RequestParam(required = false) String status,
    Model model) {

    List<Jogo> listaDeJogos;

    if (busca != null && !busca.isEmpty()) {
        // para buscar o jogo
        listaDeJogos = jogoRepository.findByTituloContainingIgnoreCase(busca);

    } else if (plataforma != null && !plataforma.isEmpty()) {
        // se escolheu uma plataforma
        listaDeJogos = jogoRepository.findByPlataforma(plataforma);

    } else if (status != null && !status.isEmpty()) {
        // filtrar jogos pelo status
        listaDeJogos = jogoRepository.findByStatus(status);

    } else {
       // exibir primeiro os jogos com maiores notas//filtrar
    listaDeJogos = jogoRepository.findAllByOrderByNotaDesc();
    }

    model.addAttribute("jogos", listaDeJogos);
    return "index";
}

    //Create abrir o formulario vazio
    @GetMapping("/jogos/novo") 

    public String novo(Model model) { 

 

        //junta as informaçoes e trasmite  para a tela 
        model.addAttribute("jogo", new Jogo()); 

 

        // retorma ao formulario 
        return "formulario"; 

    } 

 

    // recebe e envia os dados
    @PostMapping("/jogos/salvar") 

    public String salvar(@ModelAttribute Jogo jogo) { 

 

        // e como uma gaveta que salva o jogo  
        jogoRepository.save(jogo); 

 

        // salva e retorna ao formulario
        return "redirect:/jogos"; 

    } 

 

    //serve para abrir a pagina de cadastro 
    @GetMapping("/jogos/editar/{id}") 

    public String editar(@PathVariable Long id, Model model) { 

 

        // procura pelo id
        Jogo jogo = jogoRepository.findById(id).orElseThrow(); 

 

        // para colocar um dado no formulario 
        model.addAttribute("jogo", jogo); 

 

        // retorma ao formulario 
        return "formulario"; 

    } 

 

    // exclui o jogo pelo id
    @GetMapping("/jogos/excluir/{id}") 

    public String excluir(@PathVariable Long id) { 

 

        // procura o dado para excluir
        jogoRepository.deleteById(id); 

 

        // retorma ao formulario
        return "redirect:/jogos"; 

    } 

} 