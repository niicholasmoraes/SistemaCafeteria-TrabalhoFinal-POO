package com.classes.DTO;

public class Cliente extends Pessoa {

    public Cliente() {
    }

    public Cliente(int codigo) {
        setCodigo(codigo);
    }

    public Cliente(int codigo, String nome, String telefone) {
        setCodigo(codigo);
        setNome(nome);
        setTelefone(telefone);
    }

    @Override
    public String tipoPessoa() {
        return "Cliente";
    }
}
