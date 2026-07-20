/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package hortifrutimanagement;

import java.time.LocalDate;

public class Venda {

    private int idVenda;
    private Produto produto;
    private double quantidadeVendida;
    private double total;
    private LocalDate dataVenda;

    public Venda(int idVenda, Produto produto, double quantidadeVendida, double total, LocalDate dataVenda) {
        this.idVenda = idVenda;
        this.produto = produto;
        this.quantidadeVendida = quantidadeVendida;
        this.total = total;
        this.dataVenda = dataVenda;
    }

    public Venda() {
    }

    public int getIdVenda() {
        return idVenda;
    }

    public void setIdVenda(int idVenda) {
        this.idVenda = idVenda;
    }

    public Produto getProduto() {
        return produto;
    }

    public void setProduto(Produto produto) {
        this.produto = produto;
    }

    public double getQuantidadeVendida() {
        return quantidadeVendida;
    }

    public void setQuantidadeVendida(double quantidadeVendida) {
        this.quantidadeVendida = quantidadeVendida;
    }

    public double getTotal() {
        return total;
    }

    public void setTotal(double total) {
        this.total = total;
    }

    public LocalDate getDataVenda() {
        return dataVenda;
    }

    public void setDataVenda(LocalDate dataVenda) {
        this.dataVenda = dataVenda;
    }

    @Override
    public String toString() {
        return "Venda{" + "idVenda=" + idVenda + ", produto=" + produto + ", quantidadeVendida=" + quantidadeVendida + ", total=" + total + ", dataVenda=" + dataVenda + '}';
    }

}