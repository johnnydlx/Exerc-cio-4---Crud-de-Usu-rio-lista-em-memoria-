package com.senai.api.dto;

public class TrocarSenhaDto {
    private String senhaAtual;
    private String senhaNova;
    private String SenhaNovaConfirmacao;

    public TrocarSenhaDto(String senhaAtual, String senhaNova, String senhaNovaConfirmacao) {
        this.senhaAtual = senhaAtual;
        this.senhaNova = senhaNova;
        SenhaNovaConfirmacao = senhaNovaConfirmacao;
    }

    public String getSenhaAtual() {
        return senhaAtual;
    }

    public void setSenhaAtual(String senhaAtual) {
        this.senhaAtual = senhaAtual;
    }

    public String getSenhaNova() {
        return senhaNova;
    }

    public void setSenhaNova(String senhaNova) {
        this.senhaNova = senhaNova;
    }

    public String getSenhaNovaConfirmacao() {
        return SenhaNovaConfirmacao;
    }

    public void setSenhaNovaConfirmacao(String senhaNovaConfirmacao) {
        SenhaNovaConfirmacao = senhaNovaConfirmacao;
    }
}
