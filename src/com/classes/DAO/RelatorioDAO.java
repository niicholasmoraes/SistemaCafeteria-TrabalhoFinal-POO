package com.classes.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import com.classes.DTO.LinhaRelatorio;
import com.classes.Conexao.Conexao;

public class RelatorioDAO {
    // As consultas de venda consideram somente pedidos efetivamente pagos.
    public List<LinhaRelatorio> faturamentoDiario(LocalDate inicio, LocalDate fim) {
        String sql = "SELECT CAST(v.data_venda AS CHAR) AS descricao, SUM(i.quantidade*i.preco_unitario) AS valor "
                + "FROM venda v JOIN item_pedido i ON i.pedido_codigo=v.pedido_codigo "
                + "WHERE v.data_venda BETWEEN ? AND ? GROUP BY v.data_venda ORDER BY v.data_venda";
        return consultar(sql, inicio, fim, 0);
    }
    public List<LinhaRelatorio> faturamentoSemanal(LocalDate inicio, LocalDate fim) {
        String sql = "SELECT DATE_FORMAT(v.data_venda, '%x-W%v') AS descricao, SUM(i.quantidade*i.preco_unitario) AS valor "
                + "FROM venda v JOIN item_pedido i ON i.pedido_codigo=v.pedido_codigo "
                + "WHERE v.data_venda BETWEEN ? AND ? GROUP BY descricao ORDER BY descricao";
        return consultar(sql, inicio, fim, 0);
    }
    public List<LinhaRelatorio> faturamentoMensal(LocalDate inicio, LocalDate fim) {
        String sql = "SELECT DATE_FORMAT(v.data_venda, '%Y-%m') AS descricao, SUM(i.quantidade*i.preco_unitario) AS valor "
                + "FROM venda v JOIN item_pedido i ON i.pedido_codigo=v.pedido_codigo "
                + "WHERE v.data_venda BETWEEN ? AND ? GROUP BY descricao ORDER BY descricao";
        return consultar(sql, inicio, fim, 0);
    }
    public List<LinhaRelatorio> produtosMaisVendidos(LocalDate inicio, LocalDate fim) {
        String sql = "SELECT p.nome AS descricao, SUM(i.quantidade) AS valor FROM venda v "
                + "JOIN item_pedido i ON i.pedido_codigo=v.pedido_codigo JOIN produto p ON p.codigo=i.produto_codigo "
                + "WHERE v.data_venda BETWEEN ? AND ? GROUP BY p.codigo,p.nome ORDER BY valor DESC,p.nome";
        return consultar(sql, inicio, fim, 0);
    }
    public List<LinhaRelatorio> pedidosPorPeriodo(LocalDate inicio, LocalDate fim) {
        String sql = "SELECT CAST(data_pedido AS CHAR) AS descricao, COUNT(*) AS valor FROM pedido "
                + "WHERE data_pedido BETWEEN ? AND ? GROUP BY data_pedido ORDER BY data_pedido";
        return consultar(sql, inicio, fim, 0);
    }
    public List<LinhaRelatorio> estoqueProdutos() {
        // Para produtos preparados, a disponibilidade e o menor numero de porcoes
        // que os ingredientes da receita permitem produzir.
        String sql = "SELECT nome AS descricao, disponivel AS valor FROM (SELECT p.nome,p.estoque_minimo, "
                + "CASE WHEN p.tipo='PRONTO' THEN p.estoque ELSE COALESCE((SELECT FLOOR(MIN(i.estoque/r.quantidade)) "
                + "FROM receita r JOIN ingrediente i ON i.codigo=r.ingrediente_codigo WHERE r.produto_codigo=p.codigo),0) END AS disponivel "
                + "FROM produto p) AS situacao WHERE disponivel<=estoque_minimo ORDER BY disponivel,nome";
        return consultar(sql, null, null, 0);
    }
    public List<LinhaRelatorio> estoqueIngredientes() {
        String sql = "SELECT CONCAT(nome,' (',unidade,')') AS descricao, estoque AS valor FROM ingrediente "
                + "WHERE estoque<=estoque_minimo ORDER BY nome";
        return consultar(sql, null, null, 0);
    }
    public List<LinhaRelatorio> vendasPorPagamento(LocalDate inicio, LocalDate fim) {
        String sql = "SELECT v.forma_pagamento AS descricao, SUM(i.quantidade*i.preco_unitario) AS valor "
                + "FROM venda v JOIN item_pedido i ON i.pedido_codigo=v.pedido_codigo "
                + "WHERE v.data_venda BETWEEN ? AND ? GROUP BY v.forma_pagamento ORDER BY valor DESC";
        return consultar(sql, inicio, fim, 0);
    }
    public List<LinhaRelatorio> quantidadePorPagamento(LocalDate inicio, LocalDate fim) {
        String sql = "SELECT forma_pagamento AS descricao, COUNT(*) AS valor FROM venda "
                + "WHERE data_venda BETWEEN ? AND ? GROUP BY forma_pagamento ORDER BY valor DESC";
        return consultar(sql, inicio, fim, 0);
    }
    public List<LinhaRelatorio> historicoCliente(int codigo) {
        String sql = "SELECT CONCAT(v.data_venda,' | Pedido ',p.codigo,' | ',v.forma_pagamento,' | ',pr.nome,' x ',i.quantidade) AS descricao, "
                + "i.quantidade*i.preco_unitario AS valor FROM venda v JOIN pedido p ON p.codigo=v.pedido_codigo "
                + "JOIN item_pedido i ON i.pedido_codigo=p.codigo JOIN produto pr ON pr.codigo=i.produto_codigo "
                + "WHERE p.cliente_codigo=? ORDER BY v.data_venda DESC,p.codigo DESC,pr.nome";
        return consultar(sql, null, null, codigo);
    }
    private List<LinhaRelatorio> consultar(String sql, LocalDate inicio, LocalDate fim, int codigo) {
        Connection conn = null;
        try {
            conn = Conexao.conectar();
            PreparedStatement ps = conn.prepareStatement(sql);
            if (inicio != null && fim != null) {
                ps.setString(1, inicio.toString());
                ps.setString(2, fim.toString());
            } else if (codigo > 0) {
                ps.setInt(1, codigo);
            }
            ResultSet rs = ps.executeQuery();
            List<LinhaRelatorio> lista = new ArrayList<LinhaRelatorio>();
            while (rs.next()) {
                LinhaRelatorio linha = new LinhaRelatorio(rs.getString("descricao"), rs.getDouble("valor"));
                lista.add(linha);
            }
            rs.close();
            ps.close();
            return lista;
        } catch (Exception e) {
            System.out.println("Erro no relatorio: " + e.getMessage());
            return null;
        } finally {
            Conexao.fechar(conn);
        }
    }
}
