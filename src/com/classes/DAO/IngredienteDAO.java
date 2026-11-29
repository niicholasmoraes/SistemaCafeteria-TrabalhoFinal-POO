package com.classes.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import com.classes.DTO.*;
import com.classes.Conexao.Conexao;
import com.interfaces.IPersistencia;

public class IngredienteDAO implements IPersistencia<Ingrediente> {
    final String NOMEDATABELA = "ingrediente";

    @Override
    public boolean inserir(Ingrediente objeto) {
        Connection conn = null;
        try {
            conn = Conexao.conectar();
            String sql = "INSERT INTO " + NOMEDATABELA + " (nome, unidade, estoque, estoque_minimo, fornecedor_codigo) VALUES (?, ?, ?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, objeto.getNome());
            ps.setString(2, objeto.getUnidade());
            ps.setDouble(3, objeto.getEstoque());
            ps.setDouble(4, objeto.getEstoqueMinimo());
            ps.setInt(5, objeto.getFornecedor().getCodigo());
            boolean sucesso = ps.executeUpdate() > 0;
            ps.close();
            return sucesso;
        } catch (Exception e) {
            System.out.println("Erro em ingrediente: " + e.getMessage());
            return false;
        } finally {
            Conexao.fechar(conn);
        }
    }

    @Override
    public boolean alterar(Ingrediente objeto) {
        Connection conn = null;
        try {
            conn = Conexao.conectar();
            String sql = "UPDATE " + NOMEDATABELA + " SET nome=?, unidade=?, estoque=?, estoque_minimo=?, fornecedor_codigo=? WHERE codigo=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, objeto.getNome());
            ps.setString(2, objeto.getUnidade());
            ps.setDouble(3, objeto.getEstoque());
            ps.setDouble(4, objeto.getEstoqueMinimo());
            ps.setInt(5, objeto.getFornecedor().getCodigo());
            ps.setInt(6, objeto.getCodigo());
            boolean sucesso = ps.executeUpdate() > 0;
            ps.close();
            return sucesso;
        } catch (Exception e) {
            System.out.println("Erro em ingrediente: " + e.getMessage());
            return false;
        } finally {
            Conexao.fechar(conn);
        }
    }

    @Override
    public boolean excluir(Ingrediente objeto) {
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
            System.out.println("Erro em ingrediente: " + e.getMessage());
            return false;
        } finally {
            Conexao.fechar(conn);
        }
    }

    @Override
    public Ingrediente procurarPorCodigo(Ingrediente objeto) {
        Connection conn = null;
        try {
            conn = Conexao.conectar();
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM " + NOMEDATABELA + " WHERE codigo=?");
            ps.setInt(1, objeto.getCodigo());
            ResultSet rs = ps.executeQuery();
            Ingrediente resultado = null;
            if (rs.next()) {
                resultado = montarObjeto(rs);
            }
            rs.close();
            ps.close();
            return resultado;
        } catch (Exception e) {
            System.out.println("Erro em ingrediente: " + e.getMessage());
            return null;
        } finally {
            Conexao.fechar(conn);
        }
    }

    @Override
    public List<Ingrediente> pesquisarTodos() {
        Connection conn = null;
        try {
            conn = Conexao.conectar();
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM " + NOMEDATABELA + " ORDER BY codigo");
            ResultSet rs = ps.executeQuery();
            List<Ingrediente> lista = montarLista(rs);
            rs.close();
            ps.close();
            return lista;
        } catch (Exception e) {
            System.out.println("Erro em ingrediente: " + e.getMessage());
            return null;
        } finally {
            Conexao.fechar(conn);
        }
    }

    public List<Ingrediente> montarLista(ResultSet rs) throws Exception {
        List<Ingrediente> lista = new ArrayList<Ingrediente>();
        while (rs.next()) {
            lista.add(montarObjeto(rs));
        }
        return lista;
    }

    private Ingrediente montarObjeto(ResultSet rs) throws Exception {
        Ingrediente objeto = new Ingrediente();
        objeto.setCodigo(rs.getInt("codigo"));
        objeto.setNome(rs.getString("nome"));
        objeto.setUnidade(rs.getString("unidade"));
        objeto.setEstoque(rs.getDouble("estoque"));
        objeto.setEstoqueMinimo(rs.getDouble("estoque_minimo"));
        objeto.setFornecedor(new Fornecedor(rs.getInt("fornecedor_codigo")));
        return objeto;
    }
}
