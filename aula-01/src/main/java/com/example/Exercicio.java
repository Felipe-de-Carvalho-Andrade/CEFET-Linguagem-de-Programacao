package com.example;

import javax.swing.JOptionPane;

public class Exercicio {
    public static void exercicio01() {
        String nome = JOptionPane.showInputDialog("Escreva seu nome:");
        JOptionPane.showMessageDialog(null, "Olá, " + nome + "!");
    }

    public static void exercicio02() {
        int result;
        while (true) {
            String nome = JOptionPane.showInputDialog("Digite seu nome para confirmação:");
            result = JOptionPane.showConfirmDialog(null, "Seu nome é " + nome + "?", "Confirmação", JOptionPane.YES_NO_OPTION);
            if (result == JOptionPane.NO_OPTION) {
                JOptionPane.showMessageDialog(null, "Vamos tentar novamente.");
            } else {
                JOptionPane.showMessageDialog(null, "Nome confirmado com sucesso!");
                break;
            }
        }
    }

    public static void exercicio3() {
        int x = Integer.parseInt(JOptionPane.showInputDialog("Digite o primeiro número:"));
        int y = Integer.parseInt(JOptionPane.showInputDialog("Digite o segundo número:"));

        JOptionPane.showMessageDialog(null, "A soma de " + x + " + " + y + " é " + (x+y));
    }

    public static void exercicio4() {
        int x = Integer.parseInt(JOptionPane.showInputDialog("Digite um número para verificar se é par ou ímpar:"));

        if (x % 2 == 0) {
            JOptionPane.showMessageDialog(null, "O número " + x + " é par.");
        } else {
            JOptionPane.showMessageDialog(null, "O número " + x + " é ímpar.");
        }
    }

    public static void exercicio5() {
        int salario = Integer.parseInt(JOptionPane.showInputDialog("Digite seu salário:"));
        int despesas = Integer.parseInt(JOptionPane.showInputDialog("Digite o total de suas despesas:"));

        if (salario < despesas) {
            JOptionPane.showMessageDialog(null, "Atenção: seu salário é menor que suas despesas!", "Aviso", JOptionPane.WARNING_MESSAGE);
        } else {
            JOptionPane.showMessageDialog(null, "Tudo certo! Seu salário cobre suas despesas.");
        }
    }
}