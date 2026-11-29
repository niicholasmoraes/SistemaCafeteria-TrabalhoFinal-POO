package com.classes.DTO;

public class Produto {
    private int codigo;
    private String nome;
    private double preco;
    private TipoProduto tipo;
    private int estoque;
    private int estoqueMinimo;
    private Fornecedor fornecedor;

    public Produto() {
    }

    public Produto(int codigo) {
        setCodigo(codigo);
    }

    public Produto(int codigo, String nome, double preco, TipoProduto tipo, int estoque, int estoqueMinimo, Fornecedor fornecedor) {
        setCodigo(codigo);
        setNome(nome);
        setPreco(preco);
        setTipo(tipo);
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

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public TipoProduto getTipo() {
        return tipo;
    }

    public void setTipo(TipoProduto tipo) {
        this.tipo = tipo;
    }

    public int getEstoque() {
        return estoque;
    }

    public void setEstoque(int estoque) {
        this.estoque = estoque;
    }

    public int getEstoqueMinimo() {
        return estoqueMinimo;
    }

    public void setEstoqueMinimo(int estoqueMinimo) {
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
        return codigo + " | " + nome + " | R$ " + preco + " | " + tipo + " | " + (tipo == TipoProduto.PRONTO ? "Estoque: " + estoque : "Estoque pela receita") + " | Minimo: " + estoqueMinimo + " | Fornecedor: " + (fornecedor == null ? "-" : fornecedor.getCodigo());
    }
}
