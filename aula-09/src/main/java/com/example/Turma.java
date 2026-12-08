package com.example;

import java.io.Serializable;
import java.util.ArrayList;

class Turma implements Serializable {
    private String curso;
    private String turno;
    private String sala;
    private ArrayList<Aluno> alunos;
    
    public Turma(String curso, String turno, String sala) {
        this.curso = curso;
        this.turno = turno;
        this.sala = sala;
        this.alunos = new ArrayList<>();
    }
    
    public String getCurso() {
        return curso;
    }
    public void setCurso(String curso) {
        this.curso = curso;
    }
    public String getTurno() {
        return turno;
    }
    public void setTurno(String turno) {
        this.turno = turno;
    }
    public String getSala() {
        return sala;
    }
    public void setSala(String sala) {
        this.sala = sala;
    }
    public ArrayList<Aluno> getAlunos() {
        return alunos;
    }
    public void setAlunos(Aluno aluno) {
        alunos.add(aluno);
    }


}