package com.dt2.gta_vi.controller;

import com.dt2.gta_vi.entities.Armas;
import com.dt2.gta_vi.repositories.ArmasRepository;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/api/armas")
public class ArmasController {

    private final ArmasRepository repository;
    public ArmasController(ArmasRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Armas criarArma(@Valid @RequestBody Armas arma) {
        return repository.save(arma);
    }

    @GetMapping
    public List<Armas> mostrar(){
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
    public Armas buscar(@PathVariable int id){
        return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro não encontrado."));
    }

    @PutMapping("/{id}")
    public void atualizar(@PathVariable int id,
                          @Valid @RequestBody Armas a) {
        Armas armas = repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro não encontrado."));
        armas.setNome(a.getNome());
        armas.setCategoria(a.getCategoria());
        armas.setFabricante(a.getFabricante());
        armas.setImagem(a.getImagem());
        armas.setDescricao(a.getDescricao());
        repository.save(armas);
    }

}
