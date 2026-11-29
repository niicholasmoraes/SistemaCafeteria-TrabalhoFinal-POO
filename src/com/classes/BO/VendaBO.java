package com.classes.BO;

import java.time.LocalDate;
import java.util.List;
import com.classes.DTO.*;
import com.classes.DAO.VendaDAO;

public class VendaBO {
    public boolean inserir(Venda venda) {
        if (venda == null || venda.getPedido() == null || venda.getFormaPagamento() == null) {
            System.out.println("Informe o pedido e a forma de pagamento.");
            return false;
        }
        PedidoBO pedidoBO = new PedidoBO();
        Pedido pedido = pedidoBO.procurarPorCodigo(venda.getPedido());
        if (pedido == null || pedido.getStatus() != StatusPedido.ABERTO || pedido.getItens().isEmpty()) {
            System.out.println("Selecione um pedido aberto e com itens.");
            return false;
        }
        venda.setPedido(pedido);
        venda.setData(LocalDate.now());
        VendaDAO vendaDAO = new VendaDAO();
        return vendaDAO.inserir(venda);
    }
    public List<Venda> pesquisarTodos() {
        VendaDAO vendaDAO = new VendaDAO();
        return vendaDAO.pesquisarTodos();
    }
}
