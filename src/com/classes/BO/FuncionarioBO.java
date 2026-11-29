package com.classes.BO;

import java.util.List;
import com.classes.DTO.*;
import com.classes.DAO.*;
import com.interfaces.IPersistencia;

public class FuncionarioBO implements IPersistencia<Funcionario> {
    private boolean validar(Funcionario objeto) {
        return objeto != null && objeto.getNome() != null && !objeto.getNome().trim().isEmpty() && objeto.getTelefone() != null
                && objeto.getCargo() != null && !objeto.getCargo().trim().isEmpty();
    }

    @Override
    public boolean inserir(Funcionario objeto) {
        if (validar(objeto)) {
            FuncionarioDAO dao = new FuncionarioDAO();
            return dao.inserir(objeto);
        }
        System.out.println("Dados invalidos para cadastro.");
        return false;
    }

    @Override
    public boolean alterar(Funcionario objeto) {
        if (!validar(objeto) || objeto.getCodigo() <= 0) {
            return false;
        }
        FuncionarioDAO dao = new FuncionarioDAO();
        return dao.alterar(objeto);
    }

    @Override
    public boolean excluir(Funcionario objeto) {
        FuncionarioDAO dao = new FuncionarioDAO();
        return dao.excluir(objeto);
    }

    @Override
    public Funcionario procurarPorCodigo(Funcionario objeto) {
        FuncionarioDAO dao = new FuncionarioDAO();
        return dao.procurarPorCodigo(objeto);
    }

    @Override
    public List<Funcionario> pesquisarTodos() {
        FuncionarioDAO dao = new FuncionarioDAO();
        return dao.pesquisarTodos();
    }
}
