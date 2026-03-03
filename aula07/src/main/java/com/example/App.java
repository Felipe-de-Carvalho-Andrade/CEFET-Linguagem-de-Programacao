package com.example;

import javax.swing.JOptionPane;

public class App {
    public static void main(String[] args) {
        String[] opcoes = {"Freelancer", "Registrado CLT"};

        int escolha = JOptionPane.showOptionDialog(null,
                "Selecione o tipo de vendedor:",
                "Sistema de Vendas",
                JOptionPane.DEFAULT_OPTION,
                JOptionPane.INFORMATION_MESSAGE,
                null,
                opcoes,
                opcoes[0]);

        String nome = JOptionPane.showInputDialog("Digite o nome:");
        String cpf = JOptionPane.showInputDialog("Digite o CPF:");
        double vendas = Double.parseDouble(JOptionPane.showInputDialog("Digite o valor de vendas do mês:"));

        if (escolha == 0) {
            VendedorFreelancer vendedor = new VendedorFreelancer(nome, cpf, vendas);
            
            JOptionPane.showMessageDialog(null, vendedor.exibirDados());
        } else {
            double salarioBase = Double.parseDouble(JOptionPane.showInputDialog("Digite o salário base:"));
            DireitosTrabalhistas vendedor = new DireitosTrabalhistas(nome, cpf, salarioBase, vendas);

            JOptionPane.showMessageDialog(null, vendedor.exibirDados());
        }
    }
}