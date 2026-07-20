/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hortifrutimanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class FornecedorDAO {

    public boolean inserir(Fornecedor fornecedor) {

        String sql = "INSERT INTO fornecedores (nome, telefone, email, tipo_produto) VALUES (?, ?, ?, ?)";

        try (
            Connection conexao = Conexao.conectar();
            PreparedStatement stmt = conexao.prepareStatement(sql)
        ) {

            stmt.setString(1, fornecedor.getNome());
            stmt.setString(2, fornecedor.getTelefone());
            stmt.setString(3, fornecedor.getEmail());
            stmt.setString(4, fornecedor.getTipoProduto());

            stmt.executeUpdate();

            return true;

        } catch (SQLException e) {

            System.out.println("Erro: " + e.getMessage());
            return false;
        }
    }
}