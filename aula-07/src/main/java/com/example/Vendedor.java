package com.example;

public abstract class Vendedor {
    protected String nome;
    protected String cpf;
    protected double vendasMes;

    public Vendedor(String nome, String cpf, double vendasMes) {
        this.nome = nome;
        this.cpf = cpf;
        this.vendasMes = vendasMes;
    }

    public abstract double calcularSalarioFinal();

    public String dadosBasicos() {
        return "Nome: " + nome +
               "\nCPF: " + cpf +
               "\nVendas no mês: R$ " + vendasMes;
    }
}