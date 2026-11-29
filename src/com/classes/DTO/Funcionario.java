package com.classes.DTO;

public class Funcionario extends Pessoa {
    private String cargo;

    public Funcionario() {
    }

    public Funcionario(int codigo) {
        setCodigo(codigo);
    }

    public Funcionario(int codigo, String nome, String telefone, String cargo) {
        setCodigo(codigo);
        setNome(nome);
        setTelefone(telefone);
        setCargo(cargo);
    }

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    @Override
    public String tipoPessoa() {
        return "Funcionario";
    }

    @Override
    public String toString() {
        return super.toString() + " | " + cargo;
    }
}
