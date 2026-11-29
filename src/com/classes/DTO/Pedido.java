package com.classes.DTO;

import java.time.LocalDate;
import java.util.List;
import java.util.ArrayList;

public class Pedido {
    private int codigo;
    private LocalDate data;
    private Cliente cliente;
    private Funcionario funcionario;
    private StatusPedido status;
    private List<ItemPedido> itens;

    public Pedido() {
        itens = new ArrayList<ItemPedido>();
        status = StatusPedido.ABERTO;
    }
    public Pedido(int codigo) {
        this();
        setCodigo(codigo);
    }
    public int getCodigo() { return codigo; }
    public void setCodigo(int codigo) { this.codigo = codigo; }
    public LocalDate getData() { return data; }
    public void setData(LocalDate data) { this.data = data; }
    public Cliente getCliente() { return cliente; }
    public void setCliente(Cliente cliente) { this.cliente = cliente; }
    public Funcionario getFuncionario() { return funcionario; }
    public void setFuncionario(Funcionario funcionario) { this.funcionario = funcionario; }
    public StatusPedido getStatus() { return status; }
    public void setStatus(StatusPedido status) { this.status = status; }
    public List<ItemPedido> getItens() { return itens; }
    public boolean adicionarItem(ItemPedido item) {
        if (item == null || item.getProduto() == null || item.getQuantidade() <= 0) {
            return false;
        }
        for (ItemPedido i : itens) {
            if (i.getProduto().getCodigo() == item.getProduto().getCodigo()) {
                return false;
            }
        }
        itens.add(item);
        return true;
    }
    public double calcularTotal() {
        double total = 0;
        for (ItemPedido item : itens) {
            total += item.calcularSubtotal();
        }
        return total;
    }
    @Override
    public String toString() {
        return codigo + " | " + data + " | " + cliente.getNome() + " | " + status;
    }
}
