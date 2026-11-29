package com.classes.BO;

import java.util.List;
import com.classes.DTO.*;
import com.classes.DAO.*;
import com.interfaces.IPersistencia;

public class ReceitaBO implements IPersistencia<Receita> {
    private boolean validar(Receita objeto) {
        return objeto != null && objeto.getProduto() != null && objeto.getIngrediente() != null && objeto.getQuantidade() > 0
                && produtoPreparado(objeto.getProduto())
                && new IngredienteDAO().procurarPorCodigo(objeto.getIngrediente()) != null;
    }

    @Override
    public boolean inserir(Receita objeto) {
        if (validar(objeto)) {
            ReceitaDAO dao = new ReceitaDAO();
            return dao.inserir(objeto);
        }
        System.out.println("Dados invalidos para cadastro.");
        return false;
    }

    @Override
    public boolean alterar(Receita objeto) {
        if (!validar(objeto) || objeto.getCodigo() <= 0) {
            return false;
        }
        ReceitaDAO dao = new ReceitaDAO();
        return dao.alterar(objeto);
    }

    @Override
    public boolean excluir(Receita objeto) {
        ReceitaDAO dao = new ReceitaDAO();
        return dao.excluir(objeto);
    }

    @Override
    public Receita procurarPorCodigo(Receita objeto) {
        ReceitaDAO dao = new ReceitaDAO();
        return dao.procurarPorCodigo(objeto);
    }

    @Override
    public List<Receita> pesquisarTodos() {
        ReceitaDAO dao = new ReceitaDAO();
        return dao.pesquisarTodos();
    }

    private boolean produtoPreparado(Produto produto) {
        Produto completo = new ProdutoDAO().procurarPorCodigo(produto);
        return completo != null && completo.getTipo() == TipoProduto.PREPARADO;
    }
}
