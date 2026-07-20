/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package hortifrutimanagement;

import java.time.LocalDate;

public class PrecoDiario {

    private int idPreco;
    private Produto produto;
    private double preco;
    private LocalDate dataAlteracao;

    public PrecoDiario() {
    }

    public PrecoDiario(int idPreco, Produto produto, double preco, LocalDate dataAlteracao) {
        this.idPreco = idPreco;
        this.produto = produto;
        this.preco = preco;
        this.dataAlteracao = dataAlteracao;
    }

    public int getIdPreco() {
        return idPreco;
    }

    public void setIdPreco(int idPreco) {
        this.idPreco = idPreco;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public LocalDate getDataAlteracao() {
        return dataAlteracao;
    }

    public void setDataAlteracao(LocalDate dataAlteracao) {
        this.dataAlteracao = dataAlteracao;
    }

    @Override
    public String toString() {
        return "PrecoDiario{" + "idPreco=" + idPreco + ", produto=" + produto + ", preco=" + preco + ", dataAlteracao=" + dataAlteracao + '}';
    }

}
