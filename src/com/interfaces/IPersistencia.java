package com.interfaces;

import java.util.List;

// Versao reduzida da interface do exemplo MVC V3.
public interface IPersistencia<T> {
    public boolean inserir(T objeto);
    public boolean alterar(T objeto);
    public boolean excluir(T objeto);
    public T procurarPorCodigo(T objeto);
    public List<T> pesquisarTodos();
}
