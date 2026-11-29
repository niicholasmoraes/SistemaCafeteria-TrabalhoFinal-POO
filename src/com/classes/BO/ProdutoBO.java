package com.classes.BO;

import java.util.List;
import com.classes.DTO.*;
import com.classes.DAO.*;
import com.interfaces.IPersistencia;

public class ProdutoBO implements IPersistencia<Produto> {
    private boolean validar(Produto objeto) {
        return objeto != null && objeto.getNome() != null && !objeto.getNome().trim().isEmpty() && objeto.getPreco() > 0
                && objeto.getTipo() != null && objeto.getEstoque() >= 0 && objeto.getEstoqueMinimo() >= 0
                && (objeto.getTipo() == TipoProduto.PRONTO ? objeto.getFornecedor() != null
                && new FornecedorDAO().procurarPorCodigo(objeto.getFornecedor()) != null
                : objeto.getEstoque() == 0 && objeto.getFornecedor() == null);
    }

    @Override
    public boolean inserir(Produto objeto) {
        if (validar(objeto)) {
            ProdutoDAO dao = new ProdutoDAO();
            return dao.inserir(objeto);
        }
        System.out.println("Dados invalidos para cadastro.");
        return false;
    }

    @Override
    public boolean alterar(Produto objeto) {
        if (!validar(objeto) || objeto.getCodigo() <= 0) {
            return false;
        }
        Produto anterior = procurarPorCodigo(objeto);
        if (anterior == null || anterior.getTipo() != objeto.getTipo()) {
            System.out.println("O tipo do produto nao pode ser alterado.");
            return false;
        }
        ProdutoDAO dao = new ProdutoDAO();
        return dao.alterar(objeto);
    }

    @Override
    public boolean excluir(Produto objeto) {
        ProdutoDAO dao = new ProdutoDAO();
        return dao.excluir(objeto);
    }

    @Override
    public Produto procurarPorCodigo(Produto objeto) {
        ProdutoDAO dao = new ProdutoDAO();
        return dao.procurarPorCodigo(objeto);
    }

    @Override
    public List<Produto> pesquisarTodos() {
        ProdutoDAO dao = new ProdutoDAO();
        return dao.pesquisarTodos();
    }
}
