package com.example;

import java.util.ArrayList;
import java.util.Calendar;
import javax.swing.JOptionPane;

public class App {
    public static void main(String[] args) throws Exception {
        Emprestimo emprestimo01 = new Emprestimo(7, null, null, null, null);
        Emprestimo emprestimo02 = new Emprestimo(8, null, null, null, null);
        
        Livro livro01 = new Livro(01, "Primeiros Passos em Java", "Kleber", "Moderna", "2009");
        Livro livro02 = new Livro(02, "Aprender a Programar em Python", "Márcio", "Escala", "2015");
        Livro livro03 = new Livro(03, "Lógica de Programação", "Manoela", "Draco", "2020");
        Livro livro04 = new Livro(04, "C, a Linguagem Primordial", "Cristiano", "Moderna", "2000");
        Livro livro05 = new Livro(05, "Apredendo C++", "Alice", "Moderna", "2009");

        Aluno aluno01 = new Aluno(JOptionPane.showInputDialog("Digite sua matrícula:"), 
                    JOptionPane.showInputDialog("Digite seu CPF:"), JOptionPane.showInputDialog("Digite seu nome:"), 
                    JOptionPane.showInputDialog("Digite seu telefone:"));

        Aluno aluno02 = new Aluno(JOptionPane.showInputDialog("Digite sua matrícula:"), 
                    JOptionPane.showInputDialog("Digite seu CPF:"), JOptionPane.showInputDialog("Digite seu nome:"), 
                    JOptionPane.showInputDialog("Digite seu telefone:"));

        emprestimo01.setAluno(aluno01);
        Calendar data01 = Calendar.getInstance();
        data01.set(2023, 02, 25);
        emprestimo01.setDataDevolucaoPrevista(data01);
        emprestimo01.setDevolvido(false);

        ArrayList<Livro> lista01 = new ArrayList<>();
        lista01.add(livro04);
        lista01.add(livro05);
        lista01.add(livro01);
        emprestimo01.setLivros(lista01);

        ArrayList<Emprestimo> listaEmprestimo = new ArrayList<Emprestimo>();
        listaEmprestimo.add(emprestimo01);
        listaEmprestimo.add(emprestimo02);

        emprestimo02.setAluno(aluno02);
        Calendar data02 = Calendar.getInstance();
        data02.set(2023, 04, 18);
        emprestimo02.setDataDevolucaoPrevista(data02);
        emprestimo02.setDevolvido(true);

        ArrayList<Livro> lista02 = new ArrayList<>();
        lista02.add(livro01);
        lista02.add(livro03);
        lista02.add(livro02);
        emprestimo02.setLivros(lista02);

        Emprestimo emprestimo = new Emprestimo(0, null, null, null, null);
        emprestimo.vizualizarEmprestimos(listaEmprestimo);
        emprestimo.emprestimoAluno(listaEmprestimo, aluno01.getRegistroAcademico());
        emprestimo.emprestimoAluno(listaEmprestimo, aluno02.getRegistroAcademico());

    }
}
