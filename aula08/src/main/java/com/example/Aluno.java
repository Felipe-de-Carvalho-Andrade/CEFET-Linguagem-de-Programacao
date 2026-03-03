package com.example;

import javax.swing.JOptionPane;

public class Aluno extends Passageiro {
    private String registroAcademico;

    public Aluno(String nome, String registroAcademico) {
        super(nome);
        this.registroAcademico = registroAcademico;
    }

    @Override
    public double calcularPagamento(double valorPassagem) {
        valorPago = valorPassagem / 2;
        return valorPago;
    }

    @Override
    public void imprimir() {
        JOptionPane.showMessageDialog(null,
                "----- PASSAGEIRO ESTUDANTE -----\nNome: " + getNome() +
                "\nRegistro Acadêmico: " + registroAcademico +
                "\nValor pago: R$ " + valorPago);
    }
}