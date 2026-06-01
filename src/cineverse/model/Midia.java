package cineverse.model;

import java.util.ArrayList;

public abstract class Midia {
    private String titulo;
    private  String genero;
    private int anoLancamento;
    private ArrayList<Avaliacao> avaliacoes;
    private ArrayList<Comentario> comentarios;

    public Midia(String titulo, String genero, int anoLancamento){
        this.titulo = titulo;
        this.genero = genero;
        this.anoLancamento = anoLancamento;
        this.avaliacoes = new ArrayList<>();
        this.comentarios = new ArrayList<>();
    }

    public String getTitulo(){
        return titulo;
    }
    public void setTitulo(String titulo){
        this.titulo = titulo;
    }

    public String getGenero(){
        return genero;
    }
    public void setGenero(String genero){
        this.genero = genero;
    }

    public int getAnoLancamento(){
        return anoLancamento;
    }
    public void setAnoLancamento(int anoLancamento){
        this.anoLancamento = anoLancamento;
    }

    public ArrayList<Comentario> getComentarios() {
        return comentarios;
    }

    public abstract String getInfo(); //Apresentacao de um filme é diferente em Filmes e Series

    public void adicionarAvaliacao(Avaliacao avaliacao){
        avaliacoes.add(avaliacao);
    }
    public void adicionarComentario(Comentario comentario){
        comentarios.add(comentario);
    }

    public double getMediaAvaliacoes(){
        if (avaliacoes.isEmpty()) return 0;
        double somaNota = 0;
        for (Avaliacao a : avaliacoes){
            somaNota += a.getNota(); //recebe valor da nota atribuída pelo user
        }
        double media = somaNota / avaliacoes.size();
        return media;
    }
}
