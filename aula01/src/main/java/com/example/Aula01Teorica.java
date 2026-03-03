package com.example;

import javax.swing.JOptionPane;

public class Aula01Teorica {
    public static void main(String[] args) {
        int x = Integer.parseInt(JOptionPane.showInputDialog(
                "Digite um número inteiro para iniciar o programa:"));

        if (x % 2 != 0 && x >= 5) {
            JOptionPane.showMessageDialog(null, "O número " + x + " é ímpar e maior ou igual a 5!");

            int i = 0;
            do {
                JOptionPane.showMessageDialog(null, "A soma de " + x + " + " + i + " é " + (x + i));
                i++;
            } while (i <= 5);

        } else {
            JOptionPane.showMessageDialog(null, "O número " + x + " é par ou menor que 5!");

            int i = 5;
            do {
                JOptionPane.showMessageDialog(null, "A soma de " + x + " + " + i + " é " + (x + i));
                i--;
            } while (i >= 0);
        }
    }
}