package com.example;

public interface Pet {
    public static final int NUMERO_PATAS = 4;
    public static final int IDADE_MAXIMA = 30;    

    public abstract void brincar();
    public abstract void serTreinado();
    public abstract void receberAlimento();
} 