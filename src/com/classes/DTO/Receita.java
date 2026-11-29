package com.classes.DTO;

public class Receita {
    private int codigo;
    private Produto produto;
    private Ingrediente ingrediente;
    private double quantidade;

    public Receita() {
    }

    public Receita(int codigo) {
        setCodigo(codigo);
    }

    public Receita(int codigo, Produto produto, Ingrediente ingrediente, double quantidade) {
        setCodigo(codigo);
        setProduto(produto);
        setIngrediente(ingrediente);
        setQuantidade(quantidade);
    }

    public int getCodigo() {
        return codigo;
    }

    public void setCodigo(int codigo) {
        this.codigo = codigo;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public Ingrediente getIngrediente() {
        return ingrediente;
    }

    public void setIngrediente(Ingrediente ingrediente) {
        this.ingrediente = ingrediente;
    }

    public double getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(double quantidade) {
        this.quantidade = quantidade;
    }

    @Override
    public String toString() {
        return codigo + " | Produto: " + produto.getCodigo() + " | Ingrediente: " + ingrediente.getCodigo() + " | Consumo por unidade: " + quantidade;
    }
}
