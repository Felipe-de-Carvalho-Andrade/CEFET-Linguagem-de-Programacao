package com.example;

public class Cachorro extends Canideo implements Pet {
    @Override
    public void comportamento() {
        System.out.println("Os cachorros podem ser Pet");
    }
    public void brincar() {
        System.out.println("Os cachorros gostam de brincar de cabo de guerra e buscar objetos que foram " +
        "arremessados");
    }
    public void serTreinado() {
        System.out.println("Os cachorros podem ser treinados facilmente para sentar e deitar");
    }
    public void receberAlimento() {
        System.out.println("Os cachorros não precisam de caçar alimentos, pois os seus tutores já " +
        "fornecem");
    }
}
