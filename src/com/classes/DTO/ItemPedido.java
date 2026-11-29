package com.classes.DTO;

public class ItemPedido {
    private Produto produto;
    private int quantidade;
    private double precoUnitario;

    public ItemPedido() {
    }
    public ItemPedido(Produto produto, int quantidade, double precoUnitario) {
        setProduto(produto);
        setQuantidade(quantidade);
        setPrecoUnitario(precoUnitario);
    }
    public Produto getProduto() { return produto; }
    public void setProduto(Produto produto) { this.produto = produto; }
    public int getQuantidade() { return quantidade; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }
    public double getPrecoUnitario() { return precoUnitario; }
    public void setPrecoUnitario(double precoUnitario) { this.precoUnitario = precoUnitario; }
    public double calcularSubtotal() {
        return quantidade * precoUnitario;
    }
    @Override
    public String toString() {
        return produto.getNome() + " | " + quantidade + " x R$ " + precoUnitario;
    }
}
