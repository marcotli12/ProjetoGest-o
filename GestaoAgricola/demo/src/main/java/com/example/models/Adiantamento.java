package com.example.models;

import java.time.LocalDate;

public class Adiantamento {
    private int id;
    private int idProdutor;
    private LocalDate dataSolicitacao;
    private double valor;
    private String status;

    public Adiantamento(int id, int idProdutor, double valor) {
        this.id = id;
        this.idProdutor = idProdutor;
        this.valor = valor;
        this.dataSolicitacao = LocalDate.now();
        this.status = "Aprovado pelo Administrador";
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public int getIdProdutor() { return idProdutor; }
    public void setIdProdutor(int idProdutor) { this.idProdutor = idProdutor; }

    public LocalDate getDataSolicitacao() { return dataSolicitacao; }
    public void setDataSolicitacao(LocalDate dataSolicitacao) { this.dataSolicitacao = dataSolicitacao; }

    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}