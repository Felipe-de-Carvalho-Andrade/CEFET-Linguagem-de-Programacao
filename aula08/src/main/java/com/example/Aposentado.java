package com.example;

import javax.swing.JOptionPane;

public class Aposentado extends Passageiro {
    private String rg;

    public Aposentado(String nome, String rg) {
        super(nome);
        this.rg = rg;
    }

    @Override
    public double calcularPagamento(double valorPassagem) {
        valorPago = 0.0;
        return valorPago;
    }

    @Override
    public void imprimir() {
        JOptionPane.showMessageDialog(null,
                "----- PASSAGEIRO APOSENTADO -----\nNome: " + getNome() +
                "\nRG: " + rg +
                "\nValor pago: GRATUITO");
    }
}