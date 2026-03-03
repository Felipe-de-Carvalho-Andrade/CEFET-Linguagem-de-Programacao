package com.example;

import javax.swing.JOptionPane;

public class App {
    public static void main(String[] args) {

        String motorista = JOptionPane.showInputDialog("Nome do motorista:");
        double valorPassagem = Double.parseDouble(
                JOptionPane.showInputDialog("Valor da passagem:")
        );

        Onibus onibus = new Onibus(motorista);

        onibus.adicionarInterativo();
        onibus.cobrarPassagens(valorPassagem);
        onibus.imprimirPassageiros();

        JOptionPane.showMessageDialog(null,
                "TOTAL ARRECADADO: R$ " + onibus.calcularTotalArrecadado());
    }
}