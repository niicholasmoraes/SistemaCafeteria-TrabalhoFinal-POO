package com.classes.Conexao;

import java.sql.Connection;
import java.sql.DriverManager;

public class Conexao {
    final static String NOME_DO_BANCO = "cafeteria";
    
    final static String USUARIO = "root";
    final static String SENHA = "";

    public static Connection conectar() throws Exception {
        
        try {
            Class.forName("com.mysql.cj.jdbc.Driver");
        } catch (ClassNotFoundException e) {
            Class.forName("com.mysql.jdbc.Driver");
        }
        String url = "jdbc:mysql://localhost:3306/" + NOME_DO_BANCO;
        return DriverManager.getConnection(url, USUARIO, SENHA);
    }
    public static void fechar(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (Exception e) {
                System.out.println("Erro ao fechar conexao: " + e.getMessage());
            }
        }
    }
    public static void desfazer(Connection conn) {
        if (conn != null) {
            try {
                conn.rollback();
            } catch (Exception e) {
                System.out.println("Erro ao desfazer operacao: " + e.getMessage());
            }
        }
    }
}
