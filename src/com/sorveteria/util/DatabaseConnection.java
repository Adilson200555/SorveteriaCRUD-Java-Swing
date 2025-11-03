package com.sorveteria.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnection {

    private static final String URL = "jdbc:sqlite:sorveteria.db"; 

    public static Connection getConnection() {
        Connection conn = null;
        try {
            conn = DriverManager.getConnection(URL);
        } catch (SQLException e) {
            System.err.println("Erro ao conectar ao banco de dados: " + e.getMessage());
        }
        return conn;
    }

    public static void closeConnection(Connection conn) {
        if (conn != null) {
            try {
                conn.close();
            } catch (SQLException e) {
                System.err.println("Erro ao fechar conexão: " + e.getMessage());
            }
        }
    }

    public static void createTables() {
        Connection conn = null;
        try {
            conn = getConnection();
            if (conn != null) {
                String sqlUsuario = "CREATE TABLE IF NOT EXISTS Usuario (" +
                                    "idUsuario INTEGER PRIMARY KEY AUTOINCREMENT," +
                                    "login TEXT NOT NULL UNIQUE," +
                                    "senha TEXT NOT NULL," +
                                    "nome TEXT" +
                                    ");";
                conn.createStatement().execute(sqlUsuario);

                String sqlSabor = "CREATE TABLE IF NOT EXISTS Sabor (" +
                                  "idSabor INTEGER PRIMARY KEY AUTOINCREMENT," +
                                  "nome TEXT NOT NULL UNIQUE," +
                                  "descricao TEXT," +
                                  "precoPorKg REAL NOT NULL," +
                                  "estoqueKg REAL NOT NULL," +
                                  "idUsuarioCadastro INTEGER," +
                                  "FOREIGN KEY (idUsuarioCadastro) REFERENCES Usuario(idUsuario)" +
                                  ");";
                conn.createStatement().execute(sqlSabor);
                System.out.println("Tabelas (Usuario e Sabor) criadas ou já existentes com sucesso.");
            }
        } catch (SQLException e) {
            System.err.println("Erro ao criar tabelas: " + e.getMessage());
        } finally {
            closeConnection(conn);
        }
    }
}