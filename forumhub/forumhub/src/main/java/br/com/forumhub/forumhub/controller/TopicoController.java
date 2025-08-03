package br.com.forumhub.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import java.util.List;

import br.com.forumhub.model.Topico;
import br.com.forumhub.repository.TopicoRepository;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    @Autowired
    private TopicoRepository repository;

    // Criar um tópico (CREATE)
    @PostMapping
    public Topico criarTopico(@RequestBody Topico topico) {
        return repository.save(topico);
    }

    // Listar todos os tópicos (READ)
    @GetMapping
    public List<Topico> listarTopicos() {
        return repository.findAll();
    }

    // Listar um tópico específico (READ)
    @GetMapping("/{id}")
    public Topico listarUm(@PathVariable Long id) {
        return repository.findById(id).orElseThrow();
    }

    // Atualizar um tópico (UPDATE)
    @PutMapping("/{id}")
    public Topico atualizar(@PathVariable Long id, @RequestBody Topico novoTopico) {
        Topico topico = repository.findById(id).orElseThrow();
        topico.setTitulo(novoTopico.getTitulo());
        topico.setMensagem(novoTopico.getMensagem());
        topico.setAutor(novoTopico.getAutor());
        return repository.save(topico);
    }

    // Deletar um tópico (DELETE)
    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        repository.deleteById(id);
    }
}
