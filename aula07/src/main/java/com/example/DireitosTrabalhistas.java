package com.example;

public class DireitosTrabalhistas extends VendedorRegistrado {
    private double academia = 100.00;
    private double odontologia = 120.00;

    public DireitosTrabalhistas(String nome, String cpf, double salarioBase, double vendasMes) {
        super(nome, cpf, salarioBase, vendasMes);
    }

    private double descontoINSS() {
        return salarioBase * 0.08;
    }

    private double descontoTransporte() {
        return salarioBase * 0.06;
    }

    private double descontoRefeicao() {
        return salarioBase * 0.01;
    }

    public double totalDescontos() {
        return descontoINSS() + descontoTransporte() + descontoRefeicao();
    }

    private double auxilioTransporte() {
        return 12.00 * 22;
    }

    private double auxilioRefeicao() {
        return 300.00;
    }

    public double totalBeneficios() {
        return academia + odontologia + auxilioTransporte() + auxilioRefeicao();
    }

    public double salarioBruto() {
        return salarioBase + calcularComissao();
    }

    @Override
    public double calcularSalarioFinal() {
        return salarioBruto() + totalBeneficios() - totalDescontos();
    }

    public String exibirDados() {

        return super.dadosBasicos() +
               "\nTipo: Registrado CLT" +
               "\n--------------------------------" +
               "\nSalário Base: R$ " + salarioBase +
               "\nComissão: R$ " + calcularComissao() +
               "\nSalário Bruto: R$ " + salarioBruto() +
               "\n\n--- BENEFÍCIOS ---" +
               "\nAcademia: R$ " + academia +
               "\nOdontologia: R$ " + odontologia +
               "\nVale Transporte: R$ " + auxilioTransporte() +
               "\nVale Refeição: R$ " + auxilioRefeicao() +
               "\nTotal Benefícios: R$ " + totalBeneficios() +
               "\n\n--- DESCONTOS ---" +
               "\nINSS (8%): -R$ " + descontoINSS() +
               "\nTransporte (6%): -R$ " + descontoTransporte() +
               "\nRefeição (1%): -R$ " + descontoRefeicao() +
               "\nTotal Descontos: -R$ " + totalDescontos() +
               "\n\nSALÁRIO LÍQUIDO: R$ " + calcularSalarioFinal();
    }
}