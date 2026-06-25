package com.example.models;

import java.util.HashMap;
import java.util.Map;

public class PedidoCompra {
    private int id;
    private Produtor produtor;
    private Map<Muda, Integer> itens;
    private String status;

    public PedidoCompra(int id, Produtor produtor) {
        this.id = id;
        this.produtor = produtor;
        this.itens = new HashMap<>();
        this.status = "Pendente";
    }

    public void adicionarMuda(Muda muda, int quantitative) {
        if (muda != null && quantitative > 0) {
            this.itens.put(muda, this.itens.getOrDefault(muda, 0) + quantitative);
        }
    }

    public double getValorTotal() {
        double total = 0.0;
        for (Map.Entry<Muda, Integer> entry : itens.entrySet()) {
            total += entry.getKey().getPreco() * entry.getValue();
        }
        return total;
    }

    public int getId() { return id; }
    
    public Produtor getProdutor() { 
        return this.produtor;
    }
    
    public Map<Muda, Integer> getItens() { return itens; }
    
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}