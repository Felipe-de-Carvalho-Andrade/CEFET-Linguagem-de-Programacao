package com.example;

public class VendedorFreelancer extends Vendedor {
    private static final double COMISSAO = 0.15;

    public VendedorFreelancer(String nome, String cpf, double vendasMes) {
        super(nome, cpf, vendasMes);
    }

    @Override
    public double calcularSalarioFinal() {
        return vendasMes * COMISSAO;
    }

    public String exibirDados() {
        return super.dadosBasicos() +
               "\nTipo: Freelancer" +
               "\nComissão: 5%" +
               "\nSalário Final: R$ " + calcularSalarioFinal();
    }
}