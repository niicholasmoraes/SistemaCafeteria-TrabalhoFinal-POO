package com.classes.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;
import java.util.ArrayList;
import com.classes.DTO.*;
import com.classes.Conexao.Conexao;

public class PedidoDAO {
    public boolean inserir(Pedido pedido) {
        Connection conn = null;
        try {
            conn = Conexao.conectar();
            // Pedido e seus itens precisam ser gravados juntos.
            conn.setAutoCommit(false);
            String sql = "INSERT INTO pedido (data_pedido, cliente_codigo, funcionario_codigo, status) VALUES (?,?,?,?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, pedido.getData().toString());
            ps.setInt(2, pedido.getCliente().getCodigo());
            ps.setInt(3, pedido.getFuncionario().getCodigo());
            ps.setString(4, pedido.getStatus().name());
            ps.executeUpdate();
            ps.close();

            ps = conn.prepareStatement("SELECT LAST_INSERT_ID()");
            ResultSet rs = ps.executeQuery();
            rs.next();
            int codigo = rs.getInt(1);
            rs.close();
            ps.close();

            sql = "INSERT INTO item_pedido (pedido_codigo, produto_codigo, quantidade, preco_unitario) VALUES (?,?,?,?)";
            for (ItemPedido item : pedido.getItens()) {
                ps = conn.prepareStatement(sql);
                ps.setInt(1, codigo);
                ps.setInt(2, item.getProduto().getCodigo());
                ps.setInt(3, item.getQuantidade());
                ps.setDouble(4, item.getPrecoUnitario());
                ps.executeUpdate();
                ps.close();
            }
            conn.commit();
            pedido.setCodigo(codigo);
            return true;
        } catch (Exception e) {
            Conexao.desfazer(conn);
            System.out.println("Erro ao registrar pedido: " + e.getMessage());
            return false;
        } finally {
            Conexao.fechar(conn);
        }
    }

    public boolean cancelar(Pedido pedido) {
        Connection conn = null;
        try {
            conn = Conexao.conectar();
            PreparedStatement ps = conn.prepareStatement("UPDATE pedido SET status='CANCELADO' WHERE codigo=? AND status='ABERTO'");
            ps.setInt(1, pedido.getCodigo());
            boolean sucesso = ps.executeUpdate() == 1;
            ps.close();
            return sucesso;
        } catch (Exception e) {
            System.out.println("Erro ao cancelar: " + e.getMessage());
            return false;
        } finally {
            Conexao.fechar(conn);
        }
    }

    public Pedido procurarPorCodigo(Pedido pedido) {
        List<Pedido> lista = consultar(pedido.getCodigo());
        if (lista != null && !lista.isEmpty()) {
            return lista.get(0);
        }
        return null;
    }
    public List<Pedido> pesquisarTodos() {
        return consultar(0);
    }
    private List<Pedido> consultar(int codigo) {
        Connection conn = null;
        try {
            conn = Conexao.conectar();
            String sql = "SELECT p.*, c.nome AS cliente_nome, f.nome AS funcionario_nome FROM pedido p "
                    + "JOIN cliente c ON c.codigo=p.cliente_codigo JOIN funcionario f ON f.codigo=p.funcionario_codigo";
            if (codigo > 0) {
                sql += " WHERE p.codigo=?";
            }
            sql += " ORDER BY p.codigo DESC";
            PreparedStatement ps = conn.prepareStatement(sql);
            if (codigo > 0) {
                ps.setInt(1, codigo);
            }
            ResultSet rs = ps.executeQuery();
            List<Pedido> lista = new ArrayList<Pedido>();
            while (rs.next()) {
                Pedido pedido = new Pedido(rs.getInt("codigo"));
                pedido.setData(rs.getDate("data_pedido").toLocalDate());
                Cliente cliente = new Cliente(rs.getInt("cliente_codigo"));
                cliente.setNome(rs.getString("cliente_nome"));
                pedido.setCliente(cliente);
                Funcionario funcionario = new Funcionario(rs.getInt("funcionario_codigo"));
                funcionario.setNome(rs.getString("funcionario_nome"));
                pedido.setFuncionario(funcionario);
                pedido.setStatus(StatusPedido.valueOf(rs.getString("status")));
                lista.add(pedido);
            }
            rs.close();
            ps.close();
            for (Pedido pedido : lista) {
                carregarItens(conn, pedido);
            }
            return lista;
        } catch (Exception e) {
            System.out.println("Erro ao consultar pedidos: " + e.getMessage());
            return null;
        } finally {
            Conexao.fechar(conn);
        }
    }
    private void carregarItens(Connection conn, Pedido pedido) throws Exception {
        String sql = "SELECT i.*, p.nome FROM item_pedido i JOIN produto p ON p.codigo=i.produto_codigo WHERE i.pedido_codigo=? ORDER BY p.codigo";
        PreparedStatement ps = conn.prepareStatement(sql);
        ps.setInt(1, pedido.getCodigo());
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            Produto produto = new Produto(rs.getInt("produto_codigo"));
            produto.setNome(rs.getString("nome"));
            ItemPedido item = new ItemPedido(produto, rs.getInt("quantidade"), rs.getDouble("preco_unitario"));
            pedido.adicionarItem(item);
        }
        rs.close();
        ps.close();
    }
}
