package com.example;

import javax.swing.JOptionPane;

public class Pessoa {
    private String nome;
    private int idade;
    private float peso;
    private float altura;

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public int getIdade() { return idade; }
    public void setIdade(int idade) { this.idade = idade; }

    public float getPeso() { return peso; }
    public void setPeso(float peso) { this.peso = peso; }

    public float getAltura() { return altura; }
    public void setAltura(float altura) { this.altura = altura; }

    public void imc(float h, float p) {
        float imc = p / (h * h);
        String classificacao;

        if (imc < 18.5) {
            classificacao = "Abaixo do peso";
        } else if (imc < 25) {
            classificacao = "Peso normal";
        } else if (imc < 30) {
            classificacao = "Sobrepeso";
        } else {
            classificacao = "Obesidade";
        }

        JOptionPane.showMessageDialog(null, String.format("Seu IMC é %.2f (%s)", imc, classificacao));
    }
}