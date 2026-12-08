package com.example;

public class VendedorRegistrado extends Vendedor {
    protected double salarioBase;

    public VendedorRegistrado(String nome, String cpf, double salarioBase, double vendasMes) {
        super(nome, cpf, vendasMes);
        this.salarioBase = salarioBase;
    }

    protected double calcularComissao() {
        return vendasMes * 0.05;
    }

    @Override
    public double calcularSalarioFinal() {
        return salarioBase + calcularComissao();
    }
}