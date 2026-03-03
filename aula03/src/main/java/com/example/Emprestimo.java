package com.example;

import java.util.ArrayList;
import java.util.Calendar;

public class Emprestimo {
    private int idEmprestimo;
    private Aluno aluno;
    private ArrayList<Livro> livros;
    private Calendar dataEmprestimo = Calendar.getInstance();
    private Calendar dataDevolucaoPrevista = Calendar.getInstance();
    private boolean devolvido;

    public void setIdEmprestimo(int idEmprestimo) {
        this.idEmprestimo = idEmprestimo;
    }

    public void setAluno(Aluno aluno) {
        this.aluno = aluno;
    }

    public void setLivros(ArrayList<Livro> livros) {
        this.livros = livros;
    }

    public void setDataEmprestimo(Calendar dataEmprestimo) {
        this.dataEmprestimo = dataEmprestimo;
    }

    public void setDataDevolucaoPrevista(Calendar dataDevolucaoPrevista) {
        this.dataDevolucaoPrevista = dataDevolucaoPrevista;
    }

    public void setDevolvido(boolean devolvido) {
        this.devolvido = devolvido;
    }

    public boolean isDevolvido() {
        return devolvido;
    }

    public int getIdEmprestimo() {
        return idEmprestimo;
    }

    public Aluno getAluno() {
        return aluno;
    }

    public ArrayList<Livro> getLivros() {
        return livros;
    }

    public Calendar getDataEmprestimo() {
        return dataEmprestimo;
    }

    public Calendar getDataDevolucaoPrevista() {
        return dataDevolucaoPrevista;
    }

    public Emprestimo(int idEmprestimo, Aluno aluno, ArrayList<Livro> livros, Calendar dataEmprestimo,
            Calendar dataDevolucaoPrevista) {
        this.idEmprestimo = idEmprestimo;
        this.aluno = aluno;
        this.livros = livros;
        this.dataEmprestimo = dataEmprestimo;
        this.dataDevolucaoPrevista = dataDevolucaoPrevista;
    }

    public void vizualizarEmprestimos(ArrayList<Emprestimo> emprestimos) {
        for (Emprestimo emprestimo : emprestimos) {
            System.out.println("Registro Acadêmico:" + emprestimo.aluno.getRegistroAcademico());
            System.out.println("Nome:" + emprestimo.aluno.getNome());
            System.out.println("CPF:" + emprestimo.aluno.getCpf());
            System.out.println("Data de Devolução Prevista:" + emprestimo.dataDevolucaoPrevista.getTime());
            System.out.println("Devolvido:" + emprestimo.isDevolvido());
            System.out.println("Livros emprestados:");
            for (Livro livroNome : emprestimo.getLivros()) 
                System.out.println(livroNome.getTitulo());
            System.out.println("\n");
        }
    }

    public void emprestimoAluno (ArrayList<Emprestimo> emprestimos, String registroAcademico) {
           for (Emprestimo emprestimo : emprestimos) {
                if (emprestimo.aluno.getRegistroAcademico().equals(registroAcademico)) {
                    System.out.println("Registro Acadêmico:" + emprestimo.aluno.getRegistroAcademico());
                    System.out.println("Nome:" + emprestimo.aluno.getNome());
                    System.out.println("CPF:" + emprestimo.aluno.getCpf());
                    System.out.println("Data de Devolução Prevista:" + emprestimo.dataDevolucaoPrevista.getTime());
                    System.out.println("Devolvido:" + emprestimo.isDevolvido());
                    System.out.println(emprestimo.isDevolvido() + "Livros emprestados:");
                    for (Livro livroNome : emprestimo.getLivros()) 
                        System.out.println(livroNome.getTitulo());
                }
           }
           System.out.println("\n");
    }

    public void emprestimoAtrasado(ArrayList<Emprestimo> emprestimos, String registroAcademico) {
        Calendar data = Calendar.getInstance();

        for (Emprestimo emprestimo : emprestimos) {
            if ((emprestimo.aluno.getRegistroAcademico().equals(registroAcademico)) && (emprestimo.isDevolvido() == false 
                && (emprestimo.getDataDevolucaoPrevista().getTime().before(data.getTime())))) {
                System.out.println("Registro Acadêmico:" + emprestimo.aluno.getRegistroAcademico());
                System.out.println("Nome:" + emprestimo.aluno.getNome());
                System.out.println("CPF:" + emprestimo.aluno.getCpf());
                System.out.println("Data de Devolução Prevista:" + emprestimo.dataDevolucaoPrevista.getTime());
                System.out.println("Devolvido:" + emprestimo.isDevolvido());
                System.out.println(emprestimo.isDevolvido() + "Livros emprestados:");
                for (Livro livroNome : emprestimo.getLivros()) 
                    System.out.println(livroNome.getTitulo());
                System.out.println("\n");
            }
        }
    }
}