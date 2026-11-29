package com.classes.DTO;

public class Ingrediente {
    private int codigo;
    private String nome;
    private String unidade;
    private double estoque;
    private double estoqueMinimo;
    private Fornecedor fornecedor;

    public Ingrediente() {
    }

    public Ingrediente(int codigo) {
        setCodigo(codigo);
    }

    public Ingrediente(int codigo, String nome, String unidade, double estoque, double estoqueMinimo, Fornecedor fornecedor) {
        setCodigo(codigo);
        setNome(nome);
        setUnidade(unidade);
        setEstoque(estoque);
        setEstoqueMinimo(estoqueMinimo);
        setFornecedor(fornecedor);
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getUnidade() {
        return unidade;
    }

    public void setUnidade(String unidade) {
        this.unidade = unidade;
    }

    public double getEstoque() {
        return estoque;
    }

    public void setEstoque(double estoque) {
        this.estoque = estoque;
    }

    public double getEstoqueMinimo() {
        return estoqueMinimo;
    }

    public void setEstoqueMinimo(double estoqueMinimo) {
        this.estoqueMinimo = estoqueMinimo;
    }

    public Fornecedor getFornecedor() {
        return fornecedor;
    }

    public void setFornecedor(Fornecedor fornecedor) {
        this.fornecedor = fornecedor;
    }

    @Override
    public String toString() {
        return codigo + " | " + nome + " | " + estoque + " " + unidade + " | Minimo: " + estoqueMinimo + " | Fornecedor: " + (fornecedor == null ? "-" : fornecedor.getCodigo());
    }
}
