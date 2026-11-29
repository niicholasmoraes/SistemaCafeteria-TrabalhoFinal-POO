-- Sistema de Gerenciamento de Cafeteria | MySQL 8 ou superior
-- Execute este arquivo primeiro. Nao apaga bancos existentes.
CREATE DATABASE IF NOT EXISTS cafeteria DEFAULT CHARACTER SET utf8mb4;
USE cafeteria;

CREATE TABLE IF NOT EXISTS cliente (
    codigo INT NOT NULL AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL,
    telefone VARCHAR(30) NOT NULL,
    PRIMARY KEY (codigo)
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS funcionario (
    codigo INT NOT NULL AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL,
    telefone VARCHAR(30) NOT NULL,
    cargo VARCHAR(60) NOT NULL,
    PRIMARY KEY (codigo)
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS fornecedor (
    codigo INT NOT NULL AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL UNIQUE,
    telefone VARCHAR(30) NOT NULL,
    PRIMARY KEY (codigo)
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS produto (
    codigo INT NOT NULL AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL UNIQUE,
    preco DECIMAL(10,2) NOT NULL,
    tipo ENUM('PRONTO','PREPARADO') NOT NULL,
    estoque INT NOT NULL DEFAULT 0,
    estoque_minimo INT NOT NULL,
    fornecedor_codigo INT NULL,
    PRIMARY KEY (codigo),
    FOREIGN KEY (fornecedor_codigo) REFERENCES fornecedor(codigo),
    CHECK (preco > 0 AND estoque >= 0 AND estoque_minimo >= 0),
    CHECK ((tipo='PRONTO' AND fornecedor_codigo IS NOT NULL) OR
           (tipo='PREPARADO' AND estoque=0 AND fornecedor_codigo IS NULL))
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS ingrediente (
    codigo INT NOT NULL AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL UNIQUE,
    unidade VARCHAR(15) NOT NULL,
    estoque DECIMAL(12,3) NOT NULL,
    estoque_minimo DECIMAL(12,3) NOT NULL,
    fornecedor_codigo INT NOT NULL,
    PRIMARY KEY (codigo),
    FOREIGN KEY (fornecedor_codigo) REFERENCES fornecedor(codigo),
    CHECK (estoque >= 0 AND estoque_minimo >= 0)
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS receita (
    codigo INT NOT NULL AUTO_INCREMENT,
    produto_codigo INT NOT NULL,
    ingrediente_codigo INT NOT NULL,
    quantidade DECIMAL(12,3) NOT NULL,
    PRIMARY KEY (codigo),
    UNIQUE (produto_codigo, ingrediente_codigo),
    FOREIGN KEY (produto_codigo) REFERENCES produto(codigo),
    FOREIGN KEY (ingrediente_codigo) REFERENCES ingrediente(codigo),
    CHECK (quantidade > 0)
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS pedido (
    codigo INT NOT NULL AUTO_INCREMENT,
    data_pedido DATE NOT NULL,
    cliente_codigo INT NOT NULL,
    funcionario_codigo INT NOT NULL,
    status ENUM('ABERTO','FINALIZADO','CANCELADO') NOT NULL,
    PRIMARY KEY (codigo),
    FOREIGN KEY (cliente_codigo) REFERENCES cliente(codigo),
    FOREIGN KEY (funcionario_codigo) REFERENCES funcionario(codigo)
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS item_pedido (
    pedido_codigo INT NOT NULL,
    produto_codigo INT NOT NULL,
    quantidade INT NOT NULL,
    preco_unitario DECIMAL(10,2) NOT NULL,
    PRIMARY KEY (pedido_codigo, produto_codigo),
    FOREIGN KEY (pedido_codigo) REFERENCES pedido(codigo),
    FOREIGN KEY (produto_codigo) REFERENCES produto(codigo),
    CHECK (quantidade > 0 AND preco_unitario > 0)
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS venda (
    codigo INT NOT NULL AUTO_INCREMENT,
    pedido_codigo INT NOT NULL UNIQUE,
    data_venda DATE NOT NULL,
    forma_pagamento ENUM('PIX','DINHEIRO','DEBITO','CREDITO') NOT NULL,
    PRIMARY KEY (codigo),
    FOREIGN KEY (pedido_codigo) REFERENCES pedido(codigo)
) ENGINE=InnoDB;
