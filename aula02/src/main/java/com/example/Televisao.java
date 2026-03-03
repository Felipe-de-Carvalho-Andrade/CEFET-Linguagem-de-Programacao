package com.example;

import javax.swing.JOptionPane;

public class Televisao {
    private String marca;
    private String modelo; 
    private int volumeAtual = 0; 
    private int canalAtual = 1;
    
   
    private static final int VOLUME_MAXIMO = 60;
    private static final int VOLUME_MINIMO = 0;
    private static final int CANAL_MAXIMO = 300;
    private static final int CANAL_MINIMO = 1;

    public Televisao(String marca, String modelo) {
        this.setMarca(marca);
        this.setModelo(modelo);
    }
    
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getVolumeAtual() {
        return volumeAtual;
    }

    public void setVolumeAtual(int volumeAtual) {
        this.volumeAtual = volumeAtual;
    }

    public int getCanalAtual() {
        return canalAtual;
    }

    public void setCanalAtual(int canalAtual) {
        this.canalAtual = canalAtual;
    }

    public void aumentarVolume() {
        if ((volumeAtual++) > VOLUME_MAXIMO) 
            JOptionPane.showMessageDialog(null, "O volume máximo foi alcançado");
        else 
            volumeAtual++;
    }
    public void diminuirVolume() {
        if ((volumeAtual--) < VOLUME_MINIMO) 
            JOptionPane.showMessageDialog(null, "O volume mínimo foi alcançado");
        else 
            volumeAtual--;
    }
    public void aumentarCanal() {
        if ((canalAtual++) > CANAL_MAXIMO) 
            canalAtual = 1;
        else 
            canalAtual++;
    }
    public void diminuirCanal() {
        if ((canalAtual--) < CANAL_MINIMO) 
            canalAtual = 300;
        else 
            canalAtual--;
    }
    public void mudarCanalDireto(int canal) {
        if (canal >= CANAL_MINIMO && canal <= CANAL_MAXIMO) {
            canalAtual = canal;
            JOptionPane.showMessageDialog(null, "Seu canal atual é " + canal);
        } else {
            JOptionPane.showMessageDialog(null, "O canal solicitado é inváildo");
        }
    }
}
