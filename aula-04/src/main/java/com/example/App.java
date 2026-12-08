package com.example;

import java.util.ArrayList;
import java.util.Calendar;

import javax.swing.JOptionPane;


public class App {
    public static void main(String[] args) throws Exception {
        Pessoa pessoa01 = new Pessoa("256.896.745-23", "SP-50.568.579", "Roberto", "Rua B, 25");
        Aluno aluno01 = new Aluno("111.111.111-11", "2222222-2", "Fulano de Tal", "Rua A, 123", 1234, 
        "Engenharia de Software");
        
        Calendar dataAtual = Calendar.getInstance();
        
        pessoa01.mostrarDados();
        aluno01.mostrarDados();
        aluno01.mostrarDados(dataAtual);

        
        ArrayList<Pessoa> pessoas = new ArrayList<>();
        pessoas.add(pessoa01);
        pessoas.add(new Pessoa(JOptionPane.showInputDialog("Digite seu CPF: "), JOptionPane.showInputDialog("Digite seu RG: "), 
            JOptionPane.showInputDialog("Escreva seu nome: "), JOptionPane.showInputDialog("Coloque seu endereço: ")));
        ArrayList<Aluno> alunos = new ArrayList<>();
        alunos.add(aluno01);
        alunos.add(new Aluno(JOptionPane.showInputDialog("Digite seu CPF: "), JOptionPane.showInputDialog("Digite seu RG: "), 
            JOptionPane.showInputDialog("Escreva seu nome: "), JOptionPane.showInputDialog("Coloque seu endereço: "), 
            Integer.parseInt(JOptionPane.showInputDialog("Coloque seu regsitro acadêmico: ")), 
            JOptionPane.showInputDialog("Coloque o nome do seu curso: ")));
        
        aluno01.busca(alunos, 1234);
        pessoa01.busca(pessoas, "256.896.745-23");
    }
}
