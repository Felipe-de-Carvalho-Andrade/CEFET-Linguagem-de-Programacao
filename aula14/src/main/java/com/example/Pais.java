package com.example;

public class Pais {
    protected String nome;
    protected double populacaoAtual;
    protected double taxaCrescimento;
    
    public Pais(String nome, double populacaoAtual, double taxaCrescimento) {
        this.nome = nome;
        this.populacaoAtual = populacaoAtual;
        this.taxaCrescimento = taxaCrescimento;
    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public double getPopulacaoAtual() {
        return populacaoAtual;
    }
    public void setPopulacaoAtual(double populacaoAtual) {
        this.populacaoAtual = populacaoAtual;
    }
    public double getTaxaCrescimento() {
        return taxaCrescimento;
    }
    public void setTaxaCrescimento(double taxaCrescimento) {
        this.taxaCrescimento = taxaCrescimento;
    }
}