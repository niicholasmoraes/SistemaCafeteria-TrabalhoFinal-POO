package com.classes.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import com.classes.DTO.*;
import com.classes.Conexao.Conexao;

public class VendaDAO {
    public boolean inserir(Venda venda) {
        Connection conn = null;
        try {
            conn = Conexao.conectar();
            // Uma transacao evita baixar estoque sem registrar a venda.
            conn.setAutoCommit(false);
            int codigo = venda.getPedido().getCodigo();
            PreparedStatement ps = conn.prepareStatement("UPDATE pedido SET status='FINALIZADO' WHERE codigo=? AND status='ABERTO'");
            ps.setInt(1, codigo);
            int alterados = ps.executeUpdate();
            ps.close();
            if (alterados != 1) {
                throw new Exception("Pedido inexistente ou nao esta aberto.");
            }

            // Le os itens gravados no banco, nao os valores digitados no console.
            String sql = "SELECT i.produto_codigo, i.quantidade, p.tipo, p.nome FROM item_pedido i "
                    + "JOIN produto p ON p.codigo=i.produto_codigo WHERE i.pedido_codigo=? ORDER BY i.produto_codigo";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, codigo);
            ResultSet rs = ps.executeQuery();
            List<ItemPedido> itens = new ArrayList<ItemPedido>();
            while (rs.next()) {
                Produto produto = new Produto(rs.getInt("produto_codigo"));
                produto.setNome(rs.getString("nome"));
                produto.setTipo(TipoProduto.valueOf(rs.getString("tipo")));
                itens.add(new ItemPedido(produto, rs.getInt("quantidade"), 0));
            }
            rs.close();
            ps.close();
            if (itens.isEmpty()) {
                throw new Exception("Pedido sem itens.");
            }
            for (ItemPedido item : itens) {
                if (item.getProduto().getTipo() == TipoProduto.PRONTO) {
                    baixarProduto(conn, item);
                } else {
                    baixarIngredientes(conn, item);
                }
            }
            sql = "INSERT INTO venda (pedido_codigo, data_venda, forma_pagamento) VALUES (?,?,?)";
            ps = conn.prepareStatement(sql);
            ps.setInt(1, codigo);
            ps.setString(2, venda.getData().toString());
            ps.setString(3, venda.getFormaPagamento().name());
            ps.executeUpdate();
            ps.close();
            ps = conn.prepareStatement("SELECT LAST_INSERT_ID()");
            rs = ps.executeQuery();
            rs.next();
            int codigoVenda = rs.getInt(1);
            rs.close();
            ps.close();
            conn.commit();
            venda.setCodigo(codigoVenda);
            venda.getPedido().setStatus(StatusPedido.FINALIZADO);
            return true;
        } catch (Exception e) {
            Conexao.desfazer(conn);
            System.out.println("Venda nao realizada: " + e.getMessage());
            return false;
        } finally {
            Conexao.fechar(conn);
        }
    }

    private void baixarProduto(Connection conn, ItemPedido item) throws Exception {
        String sql = "UPDATE produto SET estoque=estoque-? WHERE codigo=? AND estoque>=?";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, item.getQuantidade());
        ps.setInt(2, item.getProduto().getCodigo());
        ps.setInt(3, item.getQuantidade());
        int alterados = ps.executeUpdate();
        ps.close();
        if (alterados != 1) {
            throw new Exception("Estoque insuficiente de " + item.getProduto().getNome());
        }
    }
    private void baixarIngredientes(Connection conn, ItemPedido item) throws Exception {
        String sql = "SELECT r.ingrediente_codigo, r.quantidade, i.nome FROM receita r "
                + "JOIN ingrediente i ON i.codigo=r.ingrediente_codigo WHERE r.produto_codigo=? ORDER BY r.ingrediente_codigo";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, item.getProduto().getCodigo());
        ResultSet rs = ps.executeQuery();
        List<Receita> receitas = new ArrayList<Receita>();
        while (rs.next()) {
            Ingrediente ingrediente = new Ingrediente(rs.getInt("ingrediente_codigo"));
            ingrediente.setNome(rs.getString("nome"));
            Receita receita = new Receita();
            receita.setIngrediente(ingrediente);
            receita.setQuantidade(rs.getDouble("quantidade"));
            receitas.add(receita);
        }
        rs.close();
        ps.close();
        if (receitas.isEmpty()) {
            throw new Exception("Produto sem receita: " + item.getProduto().getNome());
        }
        for (Receita receita : receitas) {
            double consumo = receita.getQuantidade() * item.getQuantidade();
            sql = "UPDATE ingrediente SET estoque=estoque-? WHERE codigo=? AND estoque>=?";
            ps = conn.prepareStatement(sql);
            ps.setDouble(1, consumo);
            ps.setInt(2, receita.getIngrediente().getCodigo());
            ps.setDouble(3, consumo);
            int alterados = ps.executeUpdate();
            ps.close();
            if (alterados != 1) {
                throw new Exception("Estoque insuficiente de " + receita.getIngrediente().getNome());
            }
        }
    }

    public List<Venda> pesquisarTodos() {
        Connection conn = null;
        try {
            conn = Conexao.conectar();
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM venda ORDER BY codigo DESC");
            ResultSet rs = ps.executeQuery();
            List<Venda> lista = new ArrayList<Venda>();
            while (rs.next()) {
                Venda venda = new Venda();
                venda.setCodigo(rs.getInt("codigo"));
                venda.setPedido(new Pedido(rs.getInt("pedido_codigo")));
                venda.setData(rs.getDate("data_venda").toLocalDate());
                venda.setFormaPagamento(FormaPagamento.valueOf(rs.getString("forma_pagamento")));
                lista.add(venda);
            }
            rs.close();
            ps.close();
            PedidoDAO pedidoDAO = new PedidoDAO();
            for (Venda venda : lista) {
                Pedido pedido = pedidoDAO.procurarPorCodigo(venda.getPedido());
                if (pedido == null) {
                    throw new Exception("Nao foi possivel carregar o pedido da venda.");
                }
                venda.setPedido(pedido);
            }
            return lista;
        } catch (Exception e) {
            System.out.println("Erro ao consultar vendas: " + e.getMessage());
            return null;
        } finally {
            Conexao.fechar(conn);
        }
    }
}
