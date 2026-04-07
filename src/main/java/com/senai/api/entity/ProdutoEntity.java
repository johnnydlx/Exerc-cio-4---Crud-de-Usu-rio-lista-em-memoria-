package com.senai.api.entity;

public class ProdutoEntity {

    private Long id;
    private String nome;
    private Double preco;
    private Long categoriaId;

    public ProdutoEntity(Long id, String nome, Double preco, Long categoriaId) {
        this.id = id;
        this.nome = nome;
        this.preco = preco;
        this.categoriaId = categoriaId;
    }

    public Long getId() { return id; }
    public String getNome() { return nome; }
    public Double getPreco() { return preco; }
    public Long getCategoriaId() { return categoriaId; }

    public void setId(Long id) { this.id = id; }
    public void setNome(String nome) { this.nome = nome; }
    public void setPreco(Double preco) { this.preco = preco; }
    public void setCategoriaId(Long categoriaId) { this.categoriaId = categoriaId; }
}