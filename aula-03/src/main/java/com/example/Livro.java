package com.example;

public class Livro {
    private int idLivro;
    private String titulo;
    private String autor;
    private String editora;
    private String anoLancamento;

    public void setIdLivro(int idLivro) {
        this.idLivro = idLivro;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public void setAutor(String autor) {
        this.autor = autor;
    }
    public void setEditora(String editora) {
        this.editora = editora;
    }
    public void setAnoLancamento(String anoLancamento) {
        this.anoLancamento = anoLancamento;
    }
    public int getIdLivro() {
        return idLivro;
    }
    public String getTitulo() {
        return titulo;
    }
    public String getAutor() {
        return autor;
    }
    public String getEditora() {
        return editora;
    }
    public String getAnoLancamento() {
        return anoLancamento;
    }

    public Livro(int idLivro, String titulo, String autor, String editora, String anoLancamento) {
        this.idLivro = idLivro;
        this.titulo = titulo;
        this.autor = autor;
        this.editora = editora;
        this.anoLancamento = anoLancamento;
    }
}
