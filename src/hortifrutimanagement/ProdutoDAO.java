/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hortifrutimanagement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class ProdutoDAO {

    public boolean inserir(Produto produto) {

        String sql = """
            INSERT INTO produtos
            (nome, categoria, quantidade, unidade, preco, id_fornecedor)
            VALUES (?, ?, ?, ?, ?, ?)
            """;

        try (
            Connection conexao = Conexao.conectar();
            PreparedStatement stmt = conexao.prepareStatement(sql)
        ) {
            stmt.setString(1, produto.getNome());
            stmt.setString(2, produto.getCategoria());
            stmt.setDouble(3, produto.getQuantidade());
            stmt.setString(4, produto.getUnidade());
            stmt.setDouble(5, produto.getPreco());
            stmt.setInt(6, produto.getFornecedor().getIdFornecedor());

            stmt.executeUpdate();
            return true;

        } catch (SQLException e) {
            System.out.println("Erro ao inserir produto: " + e.getMessage());
            return false;
        }
    }

    public ArrayList<Produto> listarProdutos() {

        ArrayList<Produto> lista = new ArrayList<>();

        String sql = "SELECT * FROM produtos";

        try (
            Connection conexao = Conexao.conectar();
            PreparedStatement stmt = conexao.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery()
        ) {

            while (rs.next()) {

                Produto produto = new Produto();

                produto.setIdProduto(rs.getInt("id_produto"));
                produto.setNome(rs.getString("nome"));
                produto.setCategoria(rs.getString("categoria"));
                produto.setQuantidade(rs.getDouble("quantidade"));
                produto.setUnidade(rs.getString("unidade"));
                produto.setPreco(rs.getDouble("preco"));

                lista.add(produto);
            }

        } catch (SQLException e) {
            System.out.println("Erro ao listar produtos: " + e.getMessage());
        }

        return lista;
    }
}
