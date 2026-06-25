package com.example.models;

import java.time.LocalDate;

public abstract class Usuario {
    private int id;
    private String nome;
    private String cpf;
    private LocalDate dataNascimento;
    private String cidade;
    private String email;

    public Usuario(int id, String nome, String cpf, LocalDate dataNascimento, String cidade, String email) {
        this.id = id;
        this.nome = nome;
        this.cpf = cpf;
        this.dataNascimento = dataNascimento;
        this.cidade = cidade;
        this.email = email;
    }

    public void exibirDados() {
        System.out.printf("[%d] Nome: %s | CPF: %s | Cidade: %s%n", id, nome, cpf, cidade);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }
    public LocalDate getDataNascimento() { return dataNascimento; }
    public void setDataNascimento(LocalDate dataNascimento) { this.dataNascimento = dataNascimento; }
    public String getCidade() { return cidade; }
    public void setCidade(String city) { this.cidade = city; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
}