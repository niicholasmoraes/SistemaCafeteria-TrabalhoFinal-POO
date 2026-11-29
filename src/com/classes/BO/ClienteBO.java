package com.classes.BO;

import java.util.List;
import com.classes.DTO.*;
import com.classes.DAO.*;
import com.interfaces.IPersistencia;

public class ClienteBO implements IPersistencia<Cliente> {
    private boolean validar(Cliente objeto) {
        return objeto != null && objeto.getNome() != null && !objeto.getNome().trim().isEmpty() && objeto.getTelefone() != null;
    }

    @Override
    public boolean inserir(Cliente objeto) {
        if (validar(objeto)) {
            ClienteDAO dao = new ClienteDAO();
            return dao.inserir(objeto);
        }
        System.out.println("Dados invalidos para cadastro.");
        return false;
    }

    @Override
    public boolean alterar(Cliente objeto) {
        if (!validar(objeto) || objeto.getCodigo() <= 0) {
            return false;
        }
        ClienteDAO dao = new ClienteDAO();
        return dao.alterar(objeto);
    }

    @Override
    public boolean excluir(Cliente objeto) {
        ClienteDAO dao = new ClienteDAO();
        return dao.excluir(objeto);
    }

    @Override
    public Cliente procurarPorCodigo(Cliente objeto) {
        ClienteDAO dao = new ClienteDAO();
        return dao.procurarPorCodigo(objeto);
    }

    @Override
    public List<Cliente> pesquisarTodos() {
        ClienteDAO dao = new ClienteDAO();
        return dao.pesquisarTodos();
    }
}
