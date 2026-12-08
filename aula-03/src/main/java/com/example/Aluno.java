package com.example;

public class Aluno {
    private String registroAcademico;
    private String cpf;
    private String nome;
    private String telefone;

    public void setRegistroAcademico(String registroAcademico) {
        this.registroAcademico = registroAcademico;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getRegistroAcademico() {
        return registroAcademico;
    }

    public String getCpf() {
        return cpf;
    }

    public String getNome() {
        return nome;
    }

    public String getTelefone() {
        return telefone;
    }

    public Aluno(String registroAcademico, String cpf, String nome, String telefone) {
        this.registroAcademico = registroAcademico;
        this.cpf = cpf;
        this.nome = nome;
        this.telefone = telefone;
    }
}
