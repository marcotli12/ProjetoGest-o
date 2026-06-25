package com.example;

import com.example.models.*;
import com.example.services.*;
import java.time.LocalDate;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import io.javalin.Javalin;
import io.javalin.http.staticfiles.Location;

public class Main {
    private static final List<PedidoCompra> pedidosGlobais = new ArrayList<>();

    public static void main(String[] args) {
        
        EstoqueService estoque = new EstoqueService();
        CaixaService caixa = new CaixaService();

        Administrador adm = new Administrador(10, "Marco Túlio Administrador", "111.222.333-44", LocalDate.of(1985, 5, 12), "Piumhi", "adm@agro.com");

        Javalin app = Javalin.create(config -> {
            config.staticFiles.add("GestaoAgricola/demo/src/main/resources/public", Location.EXTERNAL);
        }).start(8080);

        app.get("/", ctx -> {
            ctx.html(new String(Files.readAllBytes(Paths.get("GestaoAgricola/demo/src/main/resources/public/index.html"))));
        });

        app.get("/index.html", ctx -> {
            ctx.redirect("/");
        });

        app.get("/login-adm.html", ctx -> {
            ctx.html(new String(Files.readAllBytes(Paths.get("GestaoAgricola/demo/src/main/resources/public/login-adm.html"))));
        });

        app.post("/login-adm", ctx -> {
            String usuario = ctx.formParam("usuario");
            String senha = ctx.formParam("senha");

            if ("admin".equals(usuario) && "1234".equals(senha)) {
                ctx.redirect("/painel-adm.html");
            } else {
                ctx.redirect("/login-adm.html");
            }
        });

        app.get("/painel-adm.html", ctx -> {
            String htmlBase = new String(Files.readAllBytes(Paths.get("GestaoAgricola/demo/src/main/resources/public/painel-adm.html")));
            
            StringBuilder dadosTabela = new StringBuilder();
            
            for (Despesa d : caixa.getDespesas()) {
                dadosTabela.append(String.format(
                    "<tr><td><span class='badge' style='background-color: #dc3545; color: white;'>Despesa</span></td><td>%s (ADM ID: %d)</td><td>R$ %.2f</td><td><span class='badge' style='background-color: #f8d7da; color: #721c24;'>Efetuado</span></td></tr>",
                    d.getDescricao(), d.getIdAdministrador(), d.getValor()
                ));
            }
            
            for (Adiantamento a : caixa.getAdiantamentos()) {
                dadosTabela.append(String.format(
                    "<tr><td><span class='badge' style='background-color: #0d6efd; color: white;'>Adiantamento</span></td><td>Liberado p/ Produtor ID: %d</td><td>R$ %.2f</td><td><span class='badge' style='background-color: #cff4fc; color: #055160;'>%s</span></td></tr>",
                    a.getIdProdutor(), a.getValor(), a.getStatus()
                ));
            }

            for (PedidoCompra p : pedidosGlobais) {
                StringBuilder descricaoItens = new StringBuilder();
                if (p.getItens() != null) {
                    p.getItens().forEach((muda, qtd) -> 
                        descricaoItens.append(qtd).append("un de ").append(muda.getVariedade()).append(" ")
                    );
                }
                
                String celulaStatus;
                if ("Pendente".equals(p.getStatus())) {
                    celulaStatus = String.format(
                        "<div style='display: flex; align-items: center; gap: 8px;'>" +
                        "<span class='badge' style='background-color: #ffc107; color: #000;'>Pendente</span>" +
                        "<a href='/aceitar-pedido/%d' class='btn' style='background-color: #198754; color: white; padding: 2px 8px; font-size: 12px; text-decoration: none; border-radius: 4px;'>Aceitar</a>" +
                        "</div>", 
                        p.getId()
                    );
                } else {
                    celulaStatus = "<span class='badge' style='background-color: #198754; color: white;'>Aceito</span>";
                }
                
                dadosTabela.append(String.format(
                    "<tr>" +
                    "<td><span class='badge' style='background-color: #6f42c1; color: white;'>Pedido Recebido</span></td>" +
                    "<td>%s (Produtor: %s)</td>" +
                    "<td>R$ %.2f</td>" +
                    "<td>%s</td>" +
                    "</tr>",
                    descricaoItens.toString().trim(), p.getProdutor().getNome(), p.getValorTotal(), celulaStatus
                ));
            }
            
            String splitMarker = "<tbody>";
            String[] partesHtml = htmlBase.split(splitMarker);
            
            if (partesHtml.length > 1) {
                ctx.html(partesHtml[0] + splitMarker + dadosTabela.toString() + partesHtml[1]);
            } else {
                ctx.html(htmlBase);
            }
        });

        app.get("/comprar.html", ctx -> {
            String htmlBase = new String(Files.readAllBytes(Paths.get("GestaoAgricola/demo/src/main/resources/public/comprar.html")));
            
            StringBuilder dadosEstoque = new StringBuilder();
            for (Muda m : estoque.getListaMudas()) {
                dadosEstoque.append(String.format(
                    "<tr><td>%d</td><td>%s</td><td>R$ %.2f</td><td>%d un</td></tr>",
                    m.getId(), m.getVariedade(), m.getPreco(), m.getEstoque()
                ));
            }
            
            String splitMarker = "<tbody>";
            String[] partesHtml = htmlBase.split(splitMarker);
            
            if (partesHtml.length > 1) {
                ctx.html(partesHtml[0] + splitMarker + dadosEstoque.toString() + partesHtml[1]);
            } else {
                ctx.html(htmlBase);
            }
        });

        app.post("/lancar-despesa", ctx -> {
            String descricao = ctx.formParam("descricao");
            double valor = Double.parseDouble(ctx.formParam("valor"));

            int proximoId = caixa.getDespesas().size() + 1;
            Despesa novaDespesa = adm.realizarDespesa(proximoId, descricao, valor);
            caixa.adicionarDespesa(novaDespesa);

            ctx.redirect("/painel-adm.html");
        });

        app.post("/lancar-adiantamento", ctx -> {
            int idProdutor = Integer.parseInt(ctx.formParam("idProdutor"));
            double valor = Double.parseDouble(ctx.formParam("valor"));

            int proximoId = caixa.getAdiantamentos().size() + 1;
            Adiantamento novoAdiant = adm.registrarAdiantamento(proximoId, idProdutor, valor);
            caixa.adicionarAdiantamento(novoAdiant);

            ctx.redirect("/painel-adm.html");
        });
        
        app.post("/fazer-pedido", ctx -> {
            String nomeDigitado = ctx.formParam("nomeProdutor");
            int idMuda = Integer.parseInt(ctx.formParam("idMuda"));
            int quantity = Integer.parseInt(ctx.formParam("quantidade"));

            Produtor produtorComprador = new Produtor(
                pedidosGlobais.size() + 1, 
                nomeDigitado, 
                "000.000.000-00", 
                LocalDate.now(), 
                "Piumhi", 
                "produtor@cafe.com"
            );

            PedidoCompra pedido = new PedidoCompra(1000 + pedidosGlobais.size() + 1, produtorComprador);
            
            Muda mudaSelecionada = null;
            for (Muda m : estoque.getListaMudas()) {
                if (m.getId() == idMuda) {
                    mudaSelecionada = m;
                    break;
                }
            }

            if (mudaSelecionada != null) {
                pedido.adicionarMuda(mudaSelecionada, quantity);
                pedidosGlobais.add(pedido);
            }

            ctx.redirect("/comprar.html");
        });

        app.get("/aceitar-pedido/{id}", ctx -> {
            int idPedido = Integer.parseInt(ctx.pathParam("id"));
            
            for (PedidoCompra p : pedidosGlobais) {
                if (p.getId() == idPedido) {
                    p.setStatus("Aceito");
                    break;
                }
            }
            ctx.redirect("/painel-adm.html");
        });

        app.post("/limpar-historico", ctx -> {
            caixa.getDespesas().clear();
            caixa.getAdiantamentos().clear();
            pedidosGlobais.clear();
            ctx.redirect("/painel-adm.html");
        });
    }
}