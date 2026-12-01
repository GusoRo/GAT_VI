package com.dt2.gta_vi.controller;

import com.dt2.gta_vi.entities.Personagem;
import com.dt2.gta_vi.repositories.PersonagemRepository;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/api/personagens")
public class PersonagemController {

    private final PersonagemRepository repository;
    public PersonagemController(PersonagemRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Personagem criarPersonagem(@Valid @RequestBody Personagem personagem) {
        return repository.save(personagem);
    }

    @GetMapping
    public List<Personagem> mostrar(){
        return repository.findAll();
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable int id){
        if (!repository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro não encontrado.");
        }
        repository.deleteById(id);
    }

    @GetMapping("/{id}")
    public Personagem buscar(@PathVariable int id){
        return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Personagem não encontrado."));
    }

    @PutMapping("/{id}")
    public void atualizar(@PathVariable int id,
                          @Valid @RequestBody Personagem p) {
        Personagem personagem = repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro não encontrado."));
        personagem.setNome(p.getNome());
        personagem.setApelido(p.getApelido());
        personagem.setCategoria(p.getCategoria());
        personagem.setDescricao(p.getDescricao());
        personagem.setImagem(p.getImagem());
        repository.save(personagem);
    }

}
