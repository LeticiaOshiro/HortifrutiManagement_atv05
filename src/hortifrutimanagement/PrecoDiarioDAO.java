/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package hortifrutimanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class PrecoDiarioDAO {

    public boolean atualizarPreco(PrecoDiario precoDiario) {

        Connection conexao = Conexao.conectar();

        try {

            // Salva o histórico de preço
            String sql = "INSERT INTO precos_diarios (id_produto, preco, data_alteracao) VALUES (?, ?, ?)";

            PreparedStatement ps = conexao.prepareStatement(sql);

            ps.setInt(1, precoDiario.getProduto().getIdProduto());
            ps.setDouble(2, precoDiario.getPreco());
            ps.setDate(3, java.sql.Date.valueOf(precoDiario.getDataAlteracao()));

            ps.executeUpdate();

            // Atualiza o preço atual do produto
            sql = "UPDATE produtos SET preco = ? WHERE id_produto = ?";

            ps = conexao.prepareStatement(sql);

            ps.setDouble(1, precoDiario.getPreco());
            ps.setInt(2, precoDiario.getProduto().getIdProduto());

            ps.executeUpdate();

            conexao.close();

            return true;

        } catch (Exception e) {

            e.printStackTrace();
            return false;
        }
    }
}

