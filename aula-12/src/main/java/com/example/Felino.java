package com.example;

public class Felino extends Animal {
    @Override
    public void movimentar() {
        System.out.println("Os felinos são excelentes velocistas");
    }
    @Override
    public void capturarAlimento() {
        System.out.println("Os felinos usam muita velocidade e flexibilidade para perseguir e alcançar as presas");
    }
    @Override
    public void comportamento() {
        System.out.println("Alguns felinos podem ser domesticados, mas outros não");
    }
}
