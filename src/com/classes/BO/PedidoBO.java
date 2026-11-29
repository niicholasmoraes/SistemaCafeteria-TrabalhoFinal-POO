package com.classes.BO;

import java.time.LocalDate;
import java.util.List;
import com.classes.DTO.*;
import com.classes.DAO.*;

public class PedidoBO {
    public boolean inserir(Pedido pedido) {
        if (pedido == null || pedido.getCliente() == null || pedido.getFuncionario() == null
                || pedido.getItens().isEmpty() || pedido.getStatus() != StatusPedido.ABERTO) {
            System.out.println("Informe cliente, funcionario e pelo menos um item.");
            return false;
        }
        ClienteDAO clienteDAO = new ClienteDAO();
        FuncionarioDAO funcionarioDAO = new FuncionarioDAO();
        if (clienteDAO.procurarPorCodigo(pedido.getCliente()) == null
                || funcionarioDAO.procurarPorCodigo(pedido.getFuncionario()) == null) {
            System.out.println("Cliente ou funcionario inexistente.");
            return false;
        }
        ProdutoDAO produtoDAO = new ProdutoDAO();
        for (ItemPedido item : pedido.getItens()) {
            if (item == null || item.getProduto() == null || item.getQuantidade() <= 0) {
                return false;
            }
            Produto produto = produtoDAO.procurarPorCodigo(item.getProduto());
            if (produto == null) {
                return false;
            }
            // Guarda o preco na data do pedido, mesmo que o cadastro mude.
            item.setProduto(produto);
            item.setPrecoUnitario(produto.getPreco());
        }
        pedido.setData(LocalDate.now());
        PedidoDAO pedidoDAO = new PedidoDAO();
        return pedidoDAO.inserir(pedido);
    }
    public boolean cancelar(Pedido pedido) {
        PedidoDAO pedidoDAO = new PedidoDAO();
        return pedidoDAO.cancelar(pedido);
    }
    public Pedido procurarPorCodigo(Pedido pedido) {
        if (pedido == null || pedido.getCodigo() <= 0) {
            return null;
        }
        PedidoDAO pedidoDAO = new PedidoDAO();
        return pedidoDAO.procurarPorCodigo(pedido);
    }
    public List<Pedido> pesquisarTodos() {
        PedidoDAO pedidoDAO = new PedidoDAO();
        return pedidoDAO.pesquisarTodos();
    }
}
