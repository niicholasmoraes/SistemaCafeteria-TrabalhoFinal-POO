package com.classes.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import com.classes.DTO.*;
import com.classes.Conexao.Conexao;
import com.interfaces.IPersistencia;

public class ProdutoDAO implements IPersistencia<Produto> {
    final String NOMEDATABELA = "produto";

    @Override
    public boolean inserir(Produto objeto) {
        Connection conn = null;
        try {
            conn = Conexao.conectar();
            String sql = "INSERT INTO " + NOMEDATABELA + " (nome, preco, tipo, estoque, estoque_minimo, fornecedor_codigo) VALUES (?, ?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, objeto.getNome());
            ps.setDouble(2, objeto.getPreco());
            ps.setString(3, objeto.getTipo().name());
            ps.setInt(4, objeto.getEstoque());
            ps.setInt(5, objeto.getEstoqueMinimo());
            if (objeto.getFornecedor() == null) {
                ps.setNull(6, java.sql.Types.INTEGER);
            } else {
                ps.setInt(6, objeto.getFornecedor().getCodigo());
            }
            boolean sucesso = ps.executeUpdate() > 0;
            ps.close();
            return sucesso;
        } catch (Exception e) {
            System.out.println("Erro em produto: " + e.getMessage());
            return false;
        } finally {
            Conexao.fechar(conn);
        }
    }

    @Override
    public boolean alterar(Produto objeto) {
        Connection conn = null;
        try {
            conn = Conexao.conectar();
            String sql = "UPDATE " + NOMEDATABELA + " SET nome=?, preco=?, tipo=?, estoque=?, estoque_minimo=?, fornecedor_codigo=? WHERE codigo=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, objeto.getNome());
            ps.setDouble(2, objeto.getPreco());
            ps.setString(3, objeto.getTipo().name());
            ps.setInt(4, objeto.getEstoque());
            ps.setInt(5, objeto.getEstoqueMinimo());
            if (objeto.getFornecedor() == null) {
                ps.setNull(6, java.sql.Types.INTEGER);
            } else {
                ps.setInt(6, objeto.getFornecedor().getCodigo());
            }
            ps.setInt(7, objeto.getCodigo());
            boolean sucesso = ps.executeUpdate() > 0;
            ps.close();
            return sucesso;
        } catch (Exception e) {
            System.out.println("Erro em produto: " + e.getMessage());
            return false;
        } finally {
            Conexao.fechar(conn);
        }
    }

    @Override
    public boolean excluir(Produto objeto) {
        Connection conn = null;
        try {
            conn = Conexao.conectar();
            String sql = "DELETE FROM " + NOMEDATABELA + " WHERE codigo=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, objeto.getCodigo());
            boolean sucesso = ps.executeUpdate() > 0;
            ps.close();
            return sucesso;
        } catch (Exception e) {
            System.out.println("Erro em produto: " + e.getMessage());
            return false;
        } finally {
            Conexao.fechar(conn);
        }
    }

    @Override
    public Produto procurarPorCodigo(Produto objeto) {
        Connection conn = null;
        try {
            conn = Conexao.conectar();
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM " + NOMEDATABELA + " WHERE codigo=?");
            ps.setInt(1, objeto.getCodigo());
            ResultSet rs = ps.executeQuery();
            Produto resultado = null;
            if (rs.next()) {
                resultado = montarObjeto(rs);
            }
            rs.close();
            ps.close();
            return resultado;
        } catch (Exception e) {
            System.out.println("Erro em produto: " + e.getMessage());
            return null;
        } finally {
            Conexao.fechar(conn);
        }
    }

    @Override
    public List<Produto> pesquisarTodos() {
        Connection conn = null;
        try {
            conn = Conexao.conectar();
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM " + NOMEDATABELA + " ORDER BY codigo");
            ResultSet rs = ps.executeQuery();
            List<Produto> lista = montarLista(rs);
            rs.close();
            ps.close();
            return lista;
        } catch (Exception e) {
            System.out.println("Erro em produto: " + e.getMessage());
            return null;
        } finally {
            Conexao.fechar(conn);
        }
    }

    public List<Produto> montarLista(ResultSet rs) throws Exception {
        List<Produto> lista = new ArrayList<Produto>();
        while (rs.next()) {
            lista.add(montarObjeto(rs));
        }
        return lista;
    }

    private Produto montarObjeto(ResultSet rs) throws Exception {
        Produto objeto = new Produto();
        objeto.setCodigo(rs.getInt("codigo"));
        objeto.setNome(rs.getString("nome"));
        objeto.setPreco(rs.getDouble("preco"));
        objeto.setTipo(TipoProduto.valueOf(rs.getString("tipo")));
        objeto.setEstoque(rs.getInt("estoque"));
        objeto.setEstoqueMinimo(rs.getInt("estoque_minimo"));
        int codigoFornecedor = rs.getInt("fornecedor_codigo");
        if (!rs.wasNull()) {
            objeto.setFornecedor(new Fornecedor(codigoFornecedor));
        }
        return objeto;
    }
}
