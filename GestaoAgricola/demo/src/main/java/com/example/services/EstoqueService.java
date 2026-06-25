package com.example.services;

import com.example.models.Muda;
import java.util.ArrayList;
import java.util.List;

public class EstoqueService {
    private List<Muda> listaMudas = new ArrayList<>();

    public EstoqueService() {
        listaMudas.add(new Muda(1, "Café Arábica Catuaí", 2.50, 5000));
        listaMudas.add(new Muda(2, "Café Conilon", 1.80, 3500));
    }

    public List<Muda> getListaMudas() {
        return listaMudas;
    }

    public void listarEstoque() {
        System.out.println("--- Estoque Atual de Mudas ---");
        for (Muda m : listaMudas) {
            System.out.printf("ID: %d | %s | R$%.2f | Qtd: %d%n", m.getId(), m.getVariedade(), m.getPreco(), m.getEstoque());
        }
    }
}