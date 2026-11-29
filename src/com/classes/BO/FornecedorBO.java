package com.classes.BO;

import java.util.List;
import com.classes.DTO.*;
import com.classes.DAO.*;
import com.interfaces.IPersistencia;

public class FornecedorBO implements IPersistencia<Fornecedor> {
    private boolean validar(Fornecedor objeto) {
        return objeto != null && objeto.getNome() != null && !objeto.getNome().trim().isEmpty() && objeto.getTelefone() != null;
    }

    @Override
    public boolean inserir(Fornecedor objeto) {
        if (validar(objeto)) {
            FornecedorDAO dao = new FornecedorDAO();
            return dao.inserir(objeto);
        }
        System.out.println("Dados invalidos para cadastro.");
        return false;
    }

    @Override
    public boolean alterar(Fornecedor objeto) {
        if (!validar(objeto) || objeto.getCodigo() <= 0) {
            return false;
        }
        FornecedorDAO dao = new FornecedorDAO();
        return dao.alterar(objeto);
    }

    @Override
    public boolean excluir(Fornecedor objeto) {
        FornecedorDAO dao = new FornecedorDAO();
        return dao.excluir(objeto);
    }

    @Override
    public Fornecedor procurarPorCodigo(Fornecedor objeto) {
        FornecedorDAO dao = new FornecedorDAO();
        return dao.procurarPorCodigo(objeto);
    }

    @Override
    public List<Fornecedor> pesquisarTodos() {
        FornecedorDAO dao = new FornecedorDAO();
        return dao.pesquisarTodos();
    }
}
