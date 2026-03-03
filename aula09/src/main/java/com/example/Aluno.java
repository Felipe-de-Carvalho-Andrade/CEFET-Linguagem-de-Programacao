package com.example;

import java.io.Serializable;

public class Aluno implements Serializable {
    private String rA;
    private String nome;
    private double notaPOOPratica;
    private double notaPOOteorica;

    public Aluno(String rA, String nome, double notaPOOPratica, double notaPOOteorica) {
        this.rA = rA;
        this.nome = nome;
        this.notaPOOPratica = notaPOOPratica;
        this.notaPOOteorica = notaPOOteorica;
    }

    public String getrA() {
        return rA;
    }
    public void setrA(String rA) {
        this.rA = rA;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public double getNotaPOOPratica() {
        return notaPOOPratica;
    }
    public void setNotaPOOPratica(double notaPOOPratica) {
        this.notaPOOPratica = notaPOOPratica;
    }
    public double getNotaPOOteorica() {
        return notaPOOteorica;
    }
    public void setNotaPOOteorica(double notaPOOteorica) {
        this.notaPOOteorica = notaPOOteorica;
    }

}