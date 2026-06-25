package com.example.models;

public class ItemPedido {
    private Muda mudaItem;
    private int quantidade;
    private double precoUnitario;

    public ItemPedido(Muda muda, int quantidade) {
        this.mudaItem = muda;
        this.quantidade = quantidade;
        this.precoUnitario = muda.getPreco();
    }

    public double calcularSubtotal() {
        return this.quantidade * this.precoUnitario;
    }

    public Muda getMudaItem() { return mudaItem; }
    public int getQuantidade() { return quantidade; }
}