package com.example.models;

import java.time.LocalDate;

public class Despesa {
    private int id;
    private String descricao;
    private double valor;
    private LocalDate data;
    private int idAdministrador;

    public Despesa(int id, String descricao, double valor, LocalDate data, int idAdministrador) {
        this.id = id;
        this.descricao = descricao;
        this.valor = valor;
        this.data = data;
        this.idAdministrador = idAdministrador;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    
    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }
    
    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }
    
    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }
    
    public int getIdAdministrador() { return idAdministrador; }
    public void setIdAdministrador(int idAdministrador) { this.idAdministrador = idAdministrador; }
}