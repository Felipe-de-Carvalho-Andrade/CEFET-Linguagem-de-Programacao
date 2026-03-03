package com.example;

public class Gato extends Felino implements Pet {
    @Override
    public void comportamento() {
        System.out.println("Os gatos podem ser Pet");
    }
    public void brincar() {
        System.out.println("Os gatos gostam de brincar com pontos de luz e linhas");
    }
    public void serTreinado() {
        System.out.println("Os gatos podem ser treinados facilmente para " +
        "fazerem as necessidades em uma caixa de areia");
    }
    public void receberAlimento() {
        System.out.println("Os gatos não precisam de caçar alimentos, pois os seus tutores já fornecem");
    }
}
