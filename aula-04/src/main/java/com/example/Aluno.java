package com.example;

import java.util.ArrayList;

public class Aluno extends Pessoa{
    private int registroAcademico;
    private String cursoMatriculado;

    public int getRegistroAcademico() {
        return registroAcademico;
    }

    public void setRegistroAcademico(int registroAcademico) {
        this.registroAcademico = registroAcademico;
    }

    public String getCursoMatriculado() {
        return cursoMatriculado;
    }

    public void setCursoMatriculado(String cursoMatriculado) {
        this.cursoMatriculado = cursoMatriculado;
    }

    public Aluno(String cpf, String rg, String nome, String endereco, int registroAcademico, String cursoMatriculado) {
        super(cpf, rg, nome, endereco);
        this.cursoMatriculado = cursoMatriculado;
        this.registroAcademico = registroAcademico;
    }

    @Override
    public void mostrarDados() {
        super.mostrarDados();
        System.out.println("Registro acadêmico: " + registroAcademico);
        System.out.println("Curso matriculado: " + cursoMatriculado);
        System.out.println("\n");
    }


    public void busca(ArrayList<Aluno> alunos, int registroAcademico) {
        for (Aluno aluno : alunos) {
            if (aluno.registroAcademico == registroAcademico) {
                aluno.mostrarDados();
            }
        }
    }
}
