package com.mycompany.ex01;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CarroDAO {

    public void inserir(Carro carro) {
      // A SQL deve incluir a coluna PessoaId e um placeholder (?) para o valor.
        String sql = "INSERT INTO Carro (placa, modelo, ano, cor, PessoaId) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConexaoBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, carro.getPlaca());
            stmt.setString(2, carro.getModelo());
            stmt.setInt(3, carro.getAno());
            stmt.setString(4, carro.getCor());
            
            // O valor do ID do dono é adicionado no quinto placeholder.
            // A sua classe Carro deve ter o método getIdDono() que retorna um 'int'.
            stmt.setInt(5, carro.getIdDono());

            stmt.executeUpdate();
            System.out.println("Carro inserido com sucesso!");

        } catch (SQLException e) {
            System.err.println("    Erro ao inserir carro: " + e.getMessage());
        }
    }
}