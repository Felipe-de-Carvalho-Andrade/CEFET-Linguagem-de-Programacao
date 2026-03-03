package com.example;

import javax.swing.JOptionPane;

public class App {
    public static void main(String[] args) throws Exception {
        String menu = "Escolha um exercício para visualizar:\n"
                    + "1 - Exibir seu nome\n"
                    + "2 - Confirmar seu nome\n"
                    + "3 - Somar dois números\n"
                    + "4 - Verificar se um número é par ou ímpar\n"
                    + "5 - Comparar salário e despesas\n"
                    + "6 - Calcular IMC (Índice de Massa Corporal)";
        
        int opcao = Integer.parseInt(JOptionPane.showInputDialog(menu));
        
        switch(opcao) {
            case 1:
                Exercicio.exercicio01();
                break;
            case 2: 
                Exercicio.exercicio02();
                break;
            case 3: 
                Exercicio.exercicio3();
                break;
            case 4:
                Exercicio.exercicio4();
                break;
            case 5:
                Exercicio.exercicio5();
                break;
            case 6:
                Pessoa pessoa = new Pessoa();
                pessoa.setNome(JOptionPane.showInputDialog("Digite seu nome:"));
                pessoa.setIdade(Integer.parseInt(JOptionPane.showInputDialog("Digite sua idade:")));
                pessoa.setAltura(Float.parseFloat(JOptionPane.showInputDialog("Digite sua altura em metros (ex: 1.75):")));
                pessoa.setPeso(Float.parseFloat(JOptionPane.showInputDialog("Digite seu peso em kg (ex: 70.5):")));
                
                pessoa.imc(pessoa.getAltura(), pessoa.getPeso());
                break;
            default:
                JOptionPane.showMessageDialog(null, "Opção inválida! Por favor, escolha um número entre 1 e 6.");
        }
    }
}