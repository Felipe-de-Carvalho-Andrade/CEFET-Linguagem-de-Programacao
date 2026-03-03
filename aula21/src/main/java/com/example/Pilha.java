package com.example;

public class Pilha {
    private Object pilha [] ;
    private int topo;
    private static int TAMANHO= 20;

    public Pilha() {
        pilha = new Object [TAMANHO];
        topo = -1;
    }

    // retorna o tamanho da pilha
    public int tamanho() {
        return (topo +1);
    }

    //insere um novo elemento na pilha
    public void push(Object x) {
        topo ++;
        pilha [topo] = x ;
    }

    //retorna o topo da pilha (sem remover)
    public Object top() {
        if (topo >= 0)
        return (pilha[topo]) ;
        else return (null) ;
    }
    
    // remove o topo da pilha e retorna o elemento removido
    public Object pop() {
        if (topo >= 0)
        return (pilha[topo--]);
        else return (null) ;
    }
}