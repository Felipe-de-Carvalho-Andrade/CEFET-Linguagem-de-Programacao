package com.example;

public class Canideo extends Animal {
    @Override
    public void movimentar() {
        System.out.println("Os canídeos são resistentes ao fazer longas corridas");
    }
    @Override
    public void capturarAlimento() {
        System.out.println("Os canídeos utilizam o faro, velocidade constante e mordidas fortes para " +
        "perseguir e abater as presas");
    }
    @Override
    public void comportamento() {
        System.out.println("Alguns canídeos podem ser domesticados, mas outros não");
    }
}
