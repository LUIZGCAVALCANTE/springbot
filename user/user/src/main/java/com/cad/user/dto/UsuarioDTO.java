package com.cad.user.dto;

public class UsuarioDTO {


    Long id;
    String nome;
    String email;
    int idade;


    public UsuarioDTO(){


    }
    public UsuarioDTO(String nome,int idade, String email) {
        this.email = email;
        this.nome = nome;
        this.idade = idade;
    }

    public Long getId() {
        return id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }
}
