package com.example;

import java.io.*;

public class Candidato implements Serializable {
    private String numeroCandidato;
    private int quantidadeVotos;
    private String nome;

    public Candidato(String numeroCandidato, int quantidadeVotos, String nome) {
        this.numeroCandidato = numeroCandidato;
        this.quantidadeVotos = quantidadeVotos;
        this.nome = nome;
    }

    public String getNumeroCandidato() {
        return numeroCandidato;
    }
    public void setNumeroCandidato(String numeroCandidato) {
        this.numeroCandidato = numeroCandidato;
    }
    public int getQuantidadeVotos() {
        return quantidadeVotos;
    }
    public void setQuantidadeVotos(int quantidadeVotos) {
        this.quantidadeVotos = quantidadeVotos;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }

}