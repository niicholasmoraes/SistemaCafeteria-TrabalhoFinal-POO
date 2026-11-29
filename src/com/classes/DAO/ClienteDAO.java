package com.classes.DAO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import com.classes.DTO.*;
import com.classes.Conexao.Conexao;
import com.interfaces.IPersistencia;

public class ClienteDAO implements IPersistencia<Cliente> {
    final String NOMEDATABELA = "cliente";

    @Override
    public boolean inserir(Cliente objeto) {
        Connection conn = null;
        try {
            conn = Conexao.conectar();
            String sql = "INSERT INTO " + NOMEDATABELA + " (nome, telefone) VALUES (?, ?)";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, objeto.getNome());
            ps.setString(2, objeto.getTelefone());
            boolean sucesso = ps.executeUpdate() > 0;
            ps.close();
            return sucesso;
        } catch (Exception e) {
            System.out.println("Erro em cliente: " + e.getMessage());
            return false;
        } finally {
            Conexao.fechar(conn);
        }
    }

    @Override
    public boolean alterar(Cliente objeto) {
        Connection conn = null;
        try {
            conn = Conexao.conectar();
            String sql = "UPDATE " + NOMEDATABELA + " SET nome=?, telefone=? WHERE codigo=?";
            PreparedStatement ps = conn.prepareStatement(sql);
            ps.setString(1, objeto.getNome());
            ps.setString(2, objeto.getTelefone());
            ps.setInt(3, objeto.getCodigo());
            boolean sucesso = ps.executeUpdate() > 0;
            ps.close();
            return sucesso;
        } catch (Exception e) {
            System.out.println("Erro em cliente: " + e.getMessage());
            return false;
        } finally {
            Conexao.fechar(conn);
        }
    }

    @Override
    public boolean excluir(Cliente objeto) {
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
            System.out.println("Erro em cliente: " + e.getMessage());
            return false;
        } finally {
            Conexao.fechar(conn);
        }
    }

    @Override
    public Cliente procurarPorCodigo(Cliente objeto) {
        Connection conn = null;
        try {
            conn = Conexao.conectar();
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM " + NOMEDATABELA + " WHERE codigo=?");
            ps.setInt(1, objeto.getCodigo());
            ResultSet rs = ps.executeQuery();
            Cliente resultado = null;
            if (rs.next()) {
                resultado = montarObjeto(rs);
            }
            rs.close();
            ps.close();
            return resultado;
        } catch (Exception e) {
            System.out.println("Erro em cliente: " + e.getMessage());
            return null;
        } finally {
            Conexao.fechar(conn);
        }
    }

    @Override
    public List<Cliente> pesquisarTodos() {
        Connection conn = null;
        try {
            conn = Conexao.conectar();
            PreparedStatement ps = conn.prepareStatement("SELECT * FROM " + NOMEDATABELA + " ORDER BY codigo");
            ResultSet rs = ps.executeQuery();
            List<Cliente> lista = montarLista(rs);
            rs.close();
            ps.close();
            return lista;
        } catch (Exception e) {
            System.out.println("Erro em cliente: " + e.getMessage());
            return null;
        } finally {
            Conexao.fechar(conn);
        }
    }

    public List<Cliente> montarLista(ResultSet rs) throws Exception {
        List<Cliente> lista = new ArrayList<Cliente>();
        while (rs.next()) {
            lista.add(montarObjeto(rs));
        }
        return lista;
    }

    private Cliente montarObjeto(ResultSet rs) throws Exception {
        Cliente objeto = new Cliente();
        objeto.setCodigo(rs.getInt("codigo"));
        objeto.setNome(rs.getString("nome"));
        objeto.setTelefone(rs.getString("telefone"));
        return objeto;
    }
}
