package com.dt2.gta_vi.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
public class Missoes {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @NotBlank(message = "Nome é obrigatório(a).")
    @Size(max = 100, message = "Nome deve ter no máximo 100 caracteres.")
    private String nome;
    @NotBlank(message = "Local é obrigatório(a).")
    @Size(max = 100, message = "Local deve ter no máximo 100 caracteres.")
    private String local;
    @NotBlank(message = "Dificuldade é obrigatório(a).")
    @Size(max = 30, message = "Dificuldade deve ter no máximo 30 caracteres.")
    private String dificuldade;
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

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public String getDificuldade() {
        return dificuldade;
    }

    public void setDificuldade(String dificuldade) {
        this.dificuldade = dificuldade;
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

    public Missoes(String nome, String local, String dificuldade, String imagem, String descricao) {
        this.nome = nome;
        this.local = local;
        this.dificuldade = dificuldade;
        this.imagem = imagem;
        this.descricao = descricao;
    }

    public Missoes() {
    }
}
