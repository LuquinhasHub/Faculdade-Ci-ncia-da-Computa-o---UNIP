package com.mycompany.ex01;

import com.mycompany.ex01.Carro;
import com.mycompany.ex01.ConexaoBD;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class CarroDAO {

    public void inserir(Carro carro) {
        String sql = "INSERT INTO Carro (placa, modelo, ano, cor) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConexaoBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, carro.getPlaca());
            stmt.setString(2, carro.getModelo());
            stmt.setInt(3, carro.getAno());
            stmt.setString(4, carro.getCor());

            //if (carro.getDono() != null) {
               // stmt.setString(5, carro.getDono().getCpf());
           // } else {
              //  stmt.setNull(5, java.sql.Types.CHAR);
           // }

            stmt.executeUpdate();
            System.out.println("Carro inserido com sucesso!");
            
        } catch (SQLException e) {
            System.err.println("Erro ao inserir carro: " + e.getMessage());
        }
    }

    public Carro buscarPorPlaca(String placa) {
        String sql = "SELECT * FROM Carro WHERE placa = ?";
        try (Connection conn = ConexaoBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, placa);
            ResultSet rs = stmt.executeQuery();
            
            if (rs.next()) {
                Carro carro = new Carro();
                carro.setPlaca(rs.getString("placa"));
                carro.setModelo(rs.getString("modelo"));
                carro.setAno(rs.getInt("ano"));
                carro.setCor(rs.getString("cor"));
                // Aqui só pega o CPF, o nome você buscaria via PessoaDAO se precisar
                return carro;
            }
            
        } catch (SQLException e) {
            System.err.println("Erro ao buscar carro: " + e.getMessage());
        }
        return null;
    }

    public void atualizar(Carro carro) {
        String sql = "UPDATE Carro SET modelo = ?, ano = ?, cor = ?, cpf = ? WHERE placa = ?";
        try (Connection conn = ConexaoBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, carro.getModelo());
            stmt.setInt(2, carro.getAno());
            stmt.setString(3, carro.getCor());

            if (carro.getDono() != null) {
                stmt.setString(4, carro.getDono().getCpf());
            } else {
                stmt.setNull(4, java.sql.Types.CHAR);
            }

            stmt.setString(5, carro.getPlaca());
            
            stmt.executeUpdate();
            System.out.println("Carro atualizado com sucesso!");
            
        } catch (SQLException e) {
            System.err.println("Erro ao atualizar carro: " + e.getMessage());
        }
    }

    public void deletar(String placa) {
        String sql = "DELETE FROM Carro WHERE placa = ?";
        try (Connection conn = ConexaoBD.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            
            stmt.setString(1, placa);
            stmt.executeUpdate();
            System.out.println("Carro deletado com sucesso!");
            
        } catch (SQLException e) {
            System.err.println("Erro ao deletar carro: " + e.getMessage());
        }
    }
}
