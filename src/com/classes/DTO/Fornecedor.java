package com.classes.DTO;

public class Fornecedor {
    private int codigo;
    private String nome;
    private String telefone;

    public Fornecedor() {
    }

    public Fornecedor(int codigo) {
        setCodigo(codigo);
    }

    public Fornecedor(int codigo, String nome, String telefone) {
        setCodigo(codigo);
        setNome(nome);
        setTelefone(telefone);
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

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    @Override
    public String toString() {
        return codigo + " | " + nome + " | " + telefone;
    }
}
