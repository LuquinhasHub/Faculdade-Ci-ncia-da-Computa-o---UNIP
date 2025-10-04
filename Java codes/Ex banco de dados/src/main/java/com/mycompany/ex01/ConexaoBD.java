package com.mycompany.ex01;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConexaoBD {
      
    // Dados de conexão
    private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=concessionaria;trustServerCertificate=true;";
    private static final String USUARIO = "sa";
    private static final String SENHA = "12345678";

    // Método para obter a conexão
    public static Connection getConnection() throws SQLException {
        try {
            // O driver é carregado automaticamente pelo Maven
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("Driver JDBC do SQL Server não encontrado.", e);
        }
        return DriverManager.getConnection(URL, USUARIO, SENHA);
    }
}