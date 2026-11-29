package com.classes.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import com.classes.DTO.*;
import com.classes.Conexao.Conexao;
import com.interfaces.IPersistencia;

public class ReceitaDAO implements IPersistencia<Receita> {
    final String NOMEDATABELA = "receita";

    @Override
    public boolean inserir(Receita objeto) {
        Connection conn = null;
        try {
            conn = Conexao.conectar();
            String sql = "INSERT INTO " + NOMEDATABELA + " (produto_codigo, ingrediente_codigo, quantidade) VALUES (?, ?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, objeto.getProduto().getCodigo());
            ps.setInt(2, objeto.getIngrediente().getCodigo());
            ps.setDouble(3, objeto.getQuantidade());
            boolean sucesso = ps.executeUpdate() > 0;
            ps.close();
            return sucesso;
        } catch (Exception e) {
            System.out.println("Erro em receita: " + e.getMessage());
            return false;
        } finally {
            Conexao.fechar(conn);
        }
    }

    @Override
    public boolean alterar(Receita objeto) {
        Connection conn = null;
        try {
            conn = Conexao.conectar();
            String sql = "UPDATE " + NOMEDATABELA + " SET produto_codigo=?, ingrediente_codigo=?, quantidade=? WHERE codigo=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setInt(1, objeto.getProduto().getCodigo());
            ps.setInt(2, objeto.getIngrediente().getCodigo());
            ps.setDouble(3, objeto.getQuantidade());
            ps.setInt(4, objeto.getCodigo());
            boolean sucesso = ps.executeUpdate() > 0;
            ps.close();
            return sucesso;
        } catch (Exception e) {
            System.out.println("Erro em receita: " + e.getMessage());
            return false;
        } finally {
            Conexao.fechar(conn);
        }
    }

    @Override
    public boolean excluir(Receita objeto) {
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
            System.out.println("Erro em receita: " + e.getMessage());
            return false;
        } finally {
            Conexao.fechar(conn);
        }
    }

    @Override
    public Receita procurarPorCodigo(Receita objeto) {
        Connection conn = null;
        try {
            conn = Conexao.conectar();
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM " + NOMEDATABELA + " WHERE codigo=?");
            ps.setInt(1, objeto.getCodigo());
            ResultSet rs = ps.executeQuery();
            Receita resultado = null;
            if (rs.next()) {
                resultado = montarObjeto(rs);
            }
            rs.close();
            ps.close();
            return resultado;
        } catch (Exception e) {
            System.out.println("Erro em receita: " + e.getMessage());
            return null;
        } finally {
            Conexao.fechar(conn);
        }
    }

    @Override
    public List<Receita> pesquisarTodos() {
        Connection conn = null;
        try {
            conn = Conexao.conectar();
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM " + NOMEDATABELA + " ORDER BY codigo");
            ResultSet rs = ps.executeQuery();
            List<Receita> lista = montarLista(rs);
            rs.close();
            ps.close();
            return lista;
        } catch (Exception e) {
            System.out.println("Erro em receita: " + e.getMessage());
            return null;
        } finally {
            Conexao.fechar(conn);
        }
    }

    public List<Receita> montarLista(ResultSet rs) throws Exception {
        List<Receita> lista = new ArrayList<Receita>();
        while (rs.next()) {
            lista.add(montarObjeto(rs));
        }
        return lista;
    }

    private Receita montarObjeto(ResultSet rs) throws Exception {
        Receita objeto = new Receita();
        objeto.setCodigo(rs.getInt("codigo"));
        objeto.setProduto(new Produto(rs.getInt("produto_codigo")));
        objeto.setIngrediente(new Ingrediente(rs.getInt("ingrediente_codigo")));
        objeto.setQuantidade(rs.getDouble("quantidade"));
        return objeto;
    }
}
