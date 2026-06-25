package com.example.services;

import com.example.models.Despesa;
import com.example.models.Adiantamento;
import java.util.ArrayList;
import java.util.List;

public class CaixaService {
    private List<Despesa> despesas = new ArrayList<>();
    private List<Adiantamento> adiantamentos = new ArrayList<>();

    public void adicionarDespesa(Despesa d) {
        despesas.add(d);
    }

    public void adicionarAdiantamento(Adiantamento a) {
        adiantamentos.add(a);
    }

    public List<Despesa> getDespesas() {
        return despesas;
    }

    public List<Adiantamento> getAdiantamentos() {
        return adiantamentos;
    }

    public void exibirRelatorioFinanceiro() {
        System.out.println("--- Relatório Financeiro do Caixa ---");
        double totalDespesas = 0;
        for (Despesa d : despesas) {
            totalDespesas += d.getValor();
        }
        System.out.printf("Total de Despesas: R$%.2f%n", totalDespesas);
    }
}