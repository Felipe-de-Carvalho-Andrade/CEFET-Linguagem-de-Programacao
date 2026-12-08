package com.example;

import javax.swing.JOptionPane;

public class Passageiro {
    private String nome;
    protected double valorPago;

    public Passageiro(String nome) {
        this.nome = nome;
    }

    public String getNome() {
        return nome;
    }

    public double getValorPago() {
        return valorPago;
    }

    public double calcularPagamento(double valorPassagem) {
        valorPago = valorPassagem;
        return valorPago;
    }

    public void imprimir() {
        JOptionPane.showMessageDialog(null,
                "----- PASSAGEIRO REGULAR -----\nNome: " + nome +
                "\nValor pago: R$ " + valorPago);
    }
}