package com.example.models;

public class Muda {
    private int id;
    private String variedade;
    private double preco;
    private int estoque;

    public Muda(int id, String variedade, double preco, int estoque) {
        this.id = id;
        this.variedade = variedade;
        this.preco = preco;
        this.estoque = estoque;
    }

    public void reduzirEstoque(int qtd) {
        this.estoque -= qtd;
    }

    public int getId() { return id; }
    public String getVariedade() { return variedade; }
    public double getPreco() { return preco; }
    public int getEstoque() { return estoque; }
}