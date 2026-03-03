package com.example;

import java.io.*;

public class Eleitor implements Serializable {
    private String tituloEleitor;
    private String cpf;
    private String nome;

    public Eleitor(String tituloEleitor, String cpf, String nome) {
        this.tituloEleitor = tituloEleitor;
        this.cpf = cpf;
        this.nome = nome;
    }

    public String getTituloEleitor() {
        return tituloEleitor;
    }
    public void setTituloEleitor(String tituloEleitor) {
        this.tituloEleitor = tituloEleitor;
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
}