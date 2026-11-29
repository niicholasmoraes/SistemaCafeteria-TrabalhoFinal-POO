package com.classes.BO;

import java.util.List;
import com.classes.DTO.*;
import com.classes.DAO.*;
import com.interfaces.IPersistencia;

public class IngredienteBO implements IPersistencia<Ingrediente> {
    private boolean validar(Ingrediente objeto) {
        return objeto != null && objeto.getNome() != null && !objeto.getNome().trim().isEmpty() && objeto.getUnidade() != null
                && !objeto.getUnidade().trim().isEmpty() && objeto.getEstoque() >= 0 && objeto.getEstoqueMinimo() >= 0
                && objeto.getFornecedor() != null && new FornecedorDAO().procurarPorCodigo(objeto.getFornecedor()) != null;
    }

    @Override
    public boolean inserir(Ingrediente objeto) {
        if (validar(objeto)) {
            IngredienteDAO dao = new IngredienteDAO();
            return dao.inserir(objeto);
        }
        System.out.println("Dados invalidos para cadastro.");
        return false;
    }

    @Override
    public boolean alterar(Ingrediente objeto) {
        if (!validar(objeto) || objeto.getCodigo() <= 0) {
            return false;
        }
        Ingrediente anterior = procurarPorCodigo(objeto);
        if (anterior == null || !anterior.getUnidade().equals(objeto.getUnidade())) {
            System.out.println("A unidade de um ingrediente nao pode ser alterada.");
            return false;
        }
        IngredienteDAO dao = new IngredienteDAO();
        return dao.alterar(objeto);
    }

    @Override
    public boolean excluir(Ingrediente objeto) {
        IngredienteDAO dao = new IngredienteDAO();
        return dao.excluir(objeto);
    }

    @Override
    public Ingrediente procurarPorCodigo(Ingrediente objeto) {
        IngredienteDAO dao = new IngredienteDAO();
        return dao.procurarPorCodigo(objeto);
    }

    @Override
    public List<Ingrediente> pesquisarTodos() {
        IngredienteDAO dao = new IngredienteDAO();
        return dao.pesquisarTodos();
    }
}
