package com.mycompany.ex01;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class PessoaDAO {

    public int inserir(Pessoa pessoa) {
        // A SQL não deve incluir a coluna 'id'
        String sql = "INSERT INTO Pessoa (nome, cpf) VALUES (?, ?)";
        int idGerado = -1; // Valor padrão em caso de falha

        try (Connection conn = ConexaoBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            stmt.setString(1, pessoa.getNome());
            stmt.setString(2, pessoa.getCpf());
            
            // Primeiro, executa a inserção no banco de dados
            stmt.executeUpdate();

            // Em seguida, recupera o ID que foi gerado
            try (ResultSet rs = stmt.getGeneratedKeys()) {
                if (rs.next()) {
                    idGerado = rs.getInt(1); // Pega o ID da primeira coluna retornada
                    System.out.println("Pessoa inserida com sucesso! ID gerado: " + idGerado);
                }
            }
        } catch (SQLException e) {
            System.err.println("Erro ao inserir pessoa: " + e.getMessage());
        }
        return idGerado;
    }
}