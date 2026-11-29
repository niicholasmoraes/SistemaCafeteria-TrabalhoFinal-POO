package com.classes.DTO;

import java.time.LocalDate;

public class Venda {
    private int codigo;
    private Pedido pedido;
    private LocalDate data;
    private FormaPagamento formaPagamento;

    public Venda() {
    }
    public Venda(Pedido pedido, LocalDate data, FormaPagamento formaPagamento) {
        setPedido(pedido);
        setData(data);
        setFormaPagamento(formaPagamento);
    }
    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }
    public Pedido getPedido() { return pedido; }
    public void setPedido(Pedido pedido) { this.pedido = pedido; }
    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }
    public FormaPagamento getFormaPagamento() { return formaPagamento; }
    public void setFormaPagamento(FormaPagamento formaPagamento) { this.formaPagamento = formaPagamento; }
    public double calcularTotal() {
        return pedido.calcularTotal();
    }
    @Override
    public String toString() {
        return codigo + " | Pedido " + pedido.getCodigo() + " | " + data + " | " + formaPagamento;
    }
}
