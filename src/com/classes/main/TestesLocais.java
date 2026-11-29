package com.classes.main;

import com.classes.DTO.*;

// Teste simples, sem MySQL e sem bibliotecas externas.
public class TestesLocais {
    public static void main(String[] args) {
        Pessoa cliente = new Cliente(1, "Cliente teste", "0000");
        Pessoa funcionario = new Funcionario(1, "Atendente teste", "0000", "Caixa");
        if (!cliente.tipoPessoa().equals("Cliente") || !funcionario.tipoPessoa().equals("Funcionario")) {
            throw new RuntimeException("Falha no polimorfismo");
        }
        Produto cafe = new Produto(1);
        cafe.setNome("Espresso");
        Produto croissant = new Produto(5);
        croissant.setNome("Croissant");
        Pedido pedido = new Pedido();
        if (!pedido.adicionarItem(new ItemPedido(cafe, 2, 8.00))) {
            throw new RuntimeException("Falha ao adicionar item");
        }
        if (!pedido.adicionarItem(new ItemPedido(croissant, 1, 9.50))) {
            throw new RuntimeException("Falha ao adicionar segundo item");
        }
        if (pedido.adicionarItem(new ItemPedido(cafe, 1, 8.00))) {
            throw new RuntimeException("Produto repetido aceito");
        }
        if (pedido.adicionarItem(new ItemPedido(new Produto(6), 0, 8.50))) {
            throw new RuntimeException("Quantidade zero aceita");
        }
        if (pedido.calcularTotal() != 25.50) {
            throw new RuntimeException("Total incorreto");
        }
        Venda venda = new Venda();
        venda.setPedido(pedido);
        if (venda.calcularTotal() != 25.50) {
            throw new RuntimeException("Total da venda incorreto");
        }
        System.out.println("OK: heranca, polimorfismo, itens, validacoes e total de R$ 25,50.");
    }
}
