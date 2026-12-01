package com.dt2.gta_vi.controller;

import com.dt2.gta_vi.entities.Veiculos;
import com.dt2.gta_vi.repositories.VeiculosRepository;
import org.springframework.web.bind.annotation.*;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import java.util.List;

@RestController
@RequestMapping("/api/veiculos")
public class VeiculosController {

    private final VeiculosRepository repository;
    public VeiculosController(VeiculosRepository repository) {
        this.repository = repository;
    }

    @PostMapping
    public Veiculos criarVeiculos(@Valid @RequestBody Veiculos v) {
        return repository.save(v);
    }

    @GetMapping
    public List<Veiculos> mostrar(){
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
    public Veiculos buscar(@PathVariable int id){
        return repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro não encontrado."));
    }

    @PutMapping("/{id}")
    public void atualizar(@PathVariable int id,
                          @Valid @RequestBody Veiculos v) {
        Veiculos veiculos = repository.findById(id).orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Registro não encontrado."));
        veiculos.setNome(v.getNome());
        veiculos.setMarca(v.getMarca());
        veiculos.setTipo(v.getTipo());
        veiculos.setImagem(v.getImagem());
        veiculos.setDescricao(v.getDescricao());
        repository.save(veiculos);
    }

}