package com.example.models;

import java.time.LocalDate;

public class Produtor extends Usuario {
    
    public Produtor(int id, String nome, String cpf, LocalDate dataNascimento, String cidade, String email) {
        super(id, nome, cpf, dataNascimento, cidade, email);
    }

    @Override
    public void exibirDados() {
        System.out.print("[PRODUTOR] ");
        super.exibirDados();
    }

    public String getNome() {
        return super.getNome(); 
    }
}