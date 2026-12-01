package com.dt2.gta_vi.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


@Entity
public class Personagem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @NotBlank(message = "Nome é obrigatório(a).")
    @Size(max = 100, message = "Nome deve ter no máximo 100 caracteres.")
    private String nome;
    @Size(max = 100, message = "Apelido deve ter no máximo 100 caracteres.")
    private String apelido;
    @NotBlank(message = "Categoria é obrigatório(a).")
    @Size(max = 50, message = "Categoria deve ter no máximo 50 caracteres.")
    private String categoria;
    @Size(max = 500, message = "Imagem deve ter no máximo 500 caracteres.")
    private String imagem;
    @Size(max = 1000, message = "Descricao deve ter no máximo 1000 caracteres.")
    private String descricao;

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getApelido() {
        return apelido;
    }

    public void setApelido(String apelido) {
        this.apelido = apelido;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getImagem() {
        return imagem;
    }

    public void setImagem(String imagem) {
        this.imagem = imagem;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Personagem(String descricao, String apelido, String nome, String categoria, String imagem, int id) {
        this.descricao = descricao;
        this.apelido = apelido;
        this.nome = nome;
        this.categoria = categoria;
        this.imagem = imagem;
        this.id = id;
    }

    public Personagem(String nome, String apelido, String categoria, String imagem, String descricao) {
        this.nome = nome;
        this.apelido = apelido;
        this.categoria = categoria;
        this.imagem = imagem;
        this.descricao = descricao;
    }

    public Personagem() {
    }
}
