package com.dt2.gta_vi.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
public class Armas {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @NotBlank(message = "Nome é obrigatório(a).")
    @Size(max = 100, message = "Nome deve ter no máximo 100 caracteres.")
    private String nome;
    @NotBlank(message = "Categoria é obrigatório(a).")
    @Size(max = 50, message = "Categoria deve ter no máximo 50 caracteres.")
    private String categoria;
    @Size(max = 100, message = "Fabricante deve ter no máximo 100 caracteres.")
    private String fabricante;
    @Size(max = 1000, message = "Descricao deve ter no máximo 1000 caracteres.")
    private String descricao;
    @Size(max = 500, message = "Imagem deve ter no máximo 500 caracteres.")
    private String imagem;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getFabricante() {
        return fabricante;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getImagem() {
        return imagem;
    }

    public void setImagem(String imagem) {
        this.imagem = imagem;
    }

    public Armas(String nome, String categoria, String fabricante, String descricao, String imagem) {
        this.nome = nome;
        this.categoria = categoria;
        this.fabricante = fabricante;
        this.descricao = descricao;
        this.imagem = imagem;
    }

    public Armas() {
    }
}
