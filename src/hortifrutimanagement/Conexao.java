/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hortifrutimanagement;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexao {

    private static final String URL =
            "jdbc:mysql://localhost:3306/hortifruti_management"
            + "?useSSL=false&serverTimezone=America/Sao_Paulo";

    private static final String USUARIO = "root";
    private static final String SENHA = "Leticia4229!";

    public static Connection conectar() {
        try {
            Connection conexao = DriverManager.getConnection(
                    URL, USUARIO, SENHA
            );

            System.out.println("Conectado ao banco com sucesso!");
            return conexao;

        } catch (SQLException e) {
            System.out.println(
                    "Erro ao conectar ao banco: " + e.getMessage()
            );
            return null;
        }
    }
}