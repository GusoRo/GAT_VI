package com.dt2.gta_vi.entities;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
public class Veiculos {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    @NotBlank(message = "Nome é obrigatório(a).")
    @Size(max = 100, message = "Nome deve ter no máximo 100 caracteres.")
    private String nome;
    @NotBlank(message = "Marca é obrigatório(a).")
    @Size(max = 100, message = "Marca deve ter no máximo 100 caracteres.")
    private String marca;
    @NotBlank(message = "Tipo é obrigatório(a).")
    @Size(max = 50, message = "Tipo deve ter no máximo 50 caracteres.")
    private String tipo;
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

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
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

    public Veiculos(String nome, String marca, String tipo, String imagem, String descricao) {
        this.nome = nome;
        this.marca = marca;
        this.tipo = tipo;
        this.imagem = imagem;
        this.descricao = descricao;
    }

    public Veiculos() {
    }
}
