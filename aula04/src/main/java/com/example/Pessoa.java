package com.example;

import java.util.Calendar;
import java.util.ArrayList;

public class Pessoa {
    protected String cpf;
    protected String rg;
    protected String nome;
    protected String endereco;
    
    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getRg() {
        return rg;
    }

    public void setRg(String rg) {
        this.rg = rg;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public Pessoa(String cpf, String rg, String nome, String endereco) {
        this.cpf = cpf;
        this.nome = nome;
        this.rg = rg;
        this.endereco = endereco;
    }

    public void mostrarDados() {
        System.out.println("\n---Dados da Pessoa---");
        System.out.println("CPF: " + cpf);
        System.out.println("RG: " + rg);
        System.out.println("Nome: " + nome);
        System.out.println("Endereço: " + endereco);
    }
    
    public void mostrarDados(Calendar DataAtual) {
        System.out.println("\nData Atual: " + DataAtual.getTime());
        mostrarDados();
    }

    public void busca(ArrayList<Pessoa> pessoas, String cpf) {
        for (Pessoa pessoa : pessoas) 
            if (pessoa.cpf == cpf) 
                pessoa.mostrarDados();
    }
}