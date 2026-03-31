package com.senai.api.dto;

public class RespostaUsuarioDto {
    private String cpf;
    private String nome;
    private String login;


    public RespostaUsuarioDto(String cpf, String nome, String login) {
        this.cpf = cpf;
        this.nome = nome;
        this.login = login;

    }

    // Apenas Getters para visualização
    public String getCpf() { return cpf; }
    public String getNome() { return nome; }
    public String getLogin() { return login; }

}