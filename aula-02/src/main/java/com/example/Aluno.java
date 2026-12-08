package com.example;

import javax.swing.*;

public class Aluno {
    private String registroAcademico;
    private String cpf;
    private String nome;
    private int[] faltas = new int[4];
    private double[] notas = new double[4];

    public Aluno(String registroAcademico, String cpf, String nome, int[] faltas, double[] notas) {
        this.setRegistroAcademico(registroAcademico);
        this.setCpf(cpf);
        this.setNome(nome);
        this.setFaltas(faltas);
        this.setNotas(notas);
    }

    public String getRegistroAcademico() {
        return registroAcademico;
    }

    public void setRegistroAcademico(String registroAcademico) {
        this.registroAcademico = registroAcademico;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int[] getFaltas() {
        return faltas;
    }

    public void setFaltas(int[] faltas) {
        this.faltas = faltas;
    }

    public double[] getNotas() {
        return notas;
    }

    public void setNotas(double[] notas) {
        this.notas = notas;
    }

    public double calcularMedia() {
        double soma = 0;
        for (int i = 0; i < notas.length; i++) 
            soma += notas[i];
        
        return soma / notas.length;
    }
    public String calcularSituacao() {
        for (int i = 0; i < notas.length; i++) 
            if (notas[i] < 60 || faltas[i] >= 5) 
                return "Reprovado";

        return "Aprovado";
    }

    public void dados() {
        JOptionPane.showMessageDialog(null, "Nome: " + nome + "\nCPF: " + cpf +
                "\nRegistro Acadêmico: " + registroAcademico + "\nMédia: " +
                calcularMedia() + "\nSituação: " + calcularSituacao());
    }

}
