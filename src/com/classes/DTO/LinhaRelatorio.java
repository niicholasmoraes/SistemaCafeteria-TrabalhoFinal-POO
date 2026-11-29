package com.classes.DTO;

public class LinhaRelatorio {
    private String descricao;
    private double valor;

    public LinhaRelatorio() {
    }

    public LinhaRelatorio(String descricao, double valor) {
        setDescricao(descricao);
        setValor(valor);
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    @Override
    public String toString() {
        return descricao + " | " + valor;
    }
}
