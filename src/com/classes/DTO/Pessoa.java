package com.classes.DTO;

public abstract class Pessoa {
    private int codigo;
    private String nome;
    private String telefone;

    public Pessoa() {
    }

    public Pessoa(int codigo) {
        setCodigo(codigo);
    }

    public Pessoa(int codigo, String nome, String telefone) {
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

    public abstract String tipoPessoa();

    @Override
    public String toString() {
        return getCodigo() + " | " + tipoPessoa() + " | " + getNome() + " | " + getTelefone();
    }
}
