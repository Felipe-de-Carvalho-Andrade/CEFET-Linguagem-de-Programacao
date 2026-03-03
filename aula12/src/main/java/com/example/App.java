package com.example;

public class App {
    public static void main(String[] args) throws Exception {
        Cachorro cachorro = new Cachorro();
        Gato gato = new Gato();
        Lobo lobo = new Lobo();
        Tigre tigre = new Tigre();
        
        //1 - Foi possível executar as linhas abaixo, pois foi implementada a interface Pet em Cachorro
        cachorro.brincar();
        cachorro.serTreinado();
        cachorro.receberAlimento();

        //2 - Foi possível executar as linhas abaixo, pois Cachorro é filha da classe Animal onde está capturarAlimento()
        cachorro.capturarAlimento();

        //3 - Foi possível executar as linhas abaixo, pois foi implementada a interface Pet em Gato e pq ela é filha
        //da classe animal onde está locazido o método capturarAlimento()
        gato.brincar();
        gato.serTreinado();
        gato.receberAlimento();

        gato.capturarAlimento();

        //4 - Não foi possível executar as linhas abaixo, pois na classe Lobo não foi implementada a interface Pet
        //lobo.brincar()
        //lobo.serTreinado()
        //lobo.receberAlimento()

        //5 - Não foi possível executar as linhas abaixo, pois na classe Tigre não foi implementada a interface Pet
        //tigre.brincar()
        //tigre.serTreinado()
        //tigre.receberAlimento()

        //6 - Foi possível executar, pois o método movimentar() pertence a classe animal.
        Animal animal = new Animal();
        animal.movimentar();

        //7 - Foi possível executar, pois uma classe mais geral pode acessar os métodos e os atributos da classe filha desde que estes tenham
        //sido herdados da classe mãe, mesmo que eles trenham sido sobrescritos na classe filha
        animal = new Felino();
        animal.movimentar();

        //8 - Foi possível executar, pois uma classe mais geral pode acessar os métodos e os atributos da classe filha desde que estes tenham
        //sido herdados da classe mãe, mesmo que eles trenham sido sobrescritos na classe filha
        animal = new Canideo();
        animal.movimentar();

        //9 - Foi possível executar, pois uma classe mais geral pode acessar os métodos e os atributos da classe filha desde que estes tenham
        //sido herdados da classe mãe, mesmo que eles trenham sido sobrescritos na classe filha
        animal = new Cachorro();
        animal.comportamento();
        
        //10 - Não foi possível executar, pois a interface Pet só foi implementada na classe filha Cachorro e Gato e não foi algo herdado da 
        //classe mãe
        //animal.brincar();
    }
}
