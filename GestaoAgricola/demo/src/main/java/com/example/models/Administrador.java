package com.example.models;

import java.time.LocalDate;

public class Administrador extends Usuario {

    public Administrador(int id, String nome, String cpf, LocalDate dataNascimento, String cidade, String email) {
        super(id, nome, cpf, dataNascimento, cidade, email);
    }

    public Despesa realizarDespesa(int id, String descricao, double valor) {
        return new Despesa(id, descricao, valor, LocalDate.now(), this.getId());
    }

    public Adiantamento registrarAdiantamento(int id, int idProdutor, double valor) {
        return new Adiantamento(id, idProdutor, valor);
    }

    @Override
    public void exibirDados() {
        System.out.print("[ADMINISTRADOR] ");
        super.exibirDados();
    }
}