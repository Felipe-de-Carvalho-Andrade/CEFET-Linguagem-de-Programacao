package com.example;

import javax.swing.JOptionPane;

public class App {
    public static void main(String[] args) {
        int opcao = Integer.parseInt(JOptionPane.showInputDialog("Qual exercício deseja ver?"));

        switch (opcao) {
            case 1:
                exercicio01();
                break;
            case 2:
                exercicio02();
                break;
            default:
                JOptionPane.showMessageDialog(null, "Exercício inválido!", "Aviso Importante",JOptionPane.WARNING_MESSAGE);
                break;
        }
    }

    public static void exercicio01() {
        String registroAcademico =  JOptionPane.showInputDialog("Digite sua identificação: ");
        String cpf =  JOptionPane.showInputDialog("Digite seu CPF: ");
        String nome = JOptionPane.showInputDialog("Escreva seu nome completo: ");
        int[] faltas =  new int[4];
        double[] notas = new double[4];

        for (int i = 0; i < notas.length; i++) {
            faltas[i] = Integer.parseInt(JOptionPane.showInputDialog("Digite sua quantidade de faltas na disciplina " + (i+1) + ":"));
            notas[i] = Double.parseDouble(JOptionPane.showInputDialog("Digite sua notas na disciplina " + (i+1) + ":"));
        }

        Aluno aluno = new Aluno(registroAcademico, cpf, nome, faltas, notas);
        aluno.dados();
    }

    public static void exercicio02() {
        Televisao tv = new Televisao("LG", "43UQ7500");

        tv.aumentarVolume();
        tv.diminuirVolume();

        int canal = tv.getCanalAtual();
        int volume = tv.getVolumeAtual();

        JOptionPane.showMessageDialog(null, "Seu volume atual é " + volume);
        JOptionPane.showMessageDialog(null, "Seu canal atual é " + canal);

        String acao = JOptionPane.showInputDialog("Deseja aumentar ou diminuir o canal?");

        if (acao == "aumentar") {
            if (JOptionPane.showConfirmDialog(null, "Você deseja aumentar apoenas 1 canal?") == 1) 
                tv.mudarCanalDireto(Integer.parseInt(JOptionPane.showInputDialog("Digite o canal que deseja ir ")));        
            else
                tv.aumentarCanal();      
        } else {
            if (JOptionPane.showConfirmDialog(null, "Você deseja diminuir apoenas 1 canal?") == 1) 
                tv.mudarCanalDireto(Integer.parseInt(JOptionPane.showInputDialog("Digite o canal que deseja ir ")));
            else 
                tv.diminuirCanal();
        }
        
    }
}

