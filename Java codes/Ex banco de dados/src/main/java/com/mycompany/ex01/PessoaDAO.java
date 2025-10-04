package com.mycompany.ex01;

import com.mycompany.ex01.Pessoa;
import com.mycompany.ex01.ConexaoBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class PessoaDAO {

    public void inserir(Pessoa pessoa) {
        String sql = "INSERT INTO Pessoa (nome, cpf) VALUES (?, ?)";

        try (Connection conn = ConexaoBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, pessoa.getNome());
            stmt.setString(2, pessoa.getCpf());
            
            stmt.executeUpdate();
            System.out.println("Pessoa inserida com sucesso!");
            
        } catch (SQLException e) {
            System.err.println("Erro ao inserir pessoa: " + e.getMessage());
        }
    }
    
    // Você pode adicionar outros métodos, como o listarTodos, que eu já mostrei
}