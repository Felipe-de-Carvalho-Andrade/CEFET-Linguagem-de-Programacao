package com.example;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class Onibus {
    private String nomeMotorista;
    private ArrayList<Passageiro> passageiros = new ArrayList<>();

    public Onibus(String nomeMotorista) {
        this.nomeMotorista = nomeMotorista;
    }

    public void adicionarPassageiro(Passageiro p) {
        passageiros.add(p);
    }

    public void cobrarPassagens(double valorPassagem) {
        for (Passageiro p : passageiros) {
            p.calcularPagamento(valorPassagem);
        }
    }

    public double calcularTotalArrecadado() {
        double total = 0;
        for (Passageiro p : passageiros) {
            total += p.getValorPago();
        }
        return total;
    }

    public void imprimirPassageiros() {
        for (Passageiro p : passageiros) {
            p.imprimir();
        }
    }

    public void adicionarInterativo() {
        int qtd = Integer.parseInt(
                JOptionPane.showInputDialog("Quantos passageiros deseja adicionar?")
        );

        for (int i = 0; i < qtd; i++) {

            int tipo = Integer.parseInt(
                    JOptionPane.showInputDialog(
                            "Tipo:\n1 - Regular\n2 - Aluno\n3 - Aposentado")
            );

            String nome = JOptionPane.showInputDialog("Nome:");

            switch (tipo) {
                case 1:
                    adicionarPassageiro(new Passageiro(nome));
                    break;

                case 2:
                    String ra = JOptionPane.showInputDialog("Registro Acadêmico:");
                    adicionarPassageiro(new Aluno(nome, ra));
                    break;

                case 3:
                    String rg = JOptionPane.showInputDialog("RG:");
                    adicionarPassageiro(new Aposentado(nome, rg));
                    break;

                default:
                    JOptionPane.showMessageDialog(null, "Tipo inválido!");
            }
        }
    }
}