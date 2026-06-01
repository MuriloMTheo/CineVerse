package cineverse.model;

public class Filme extends Midia {
    private String diretor;
    private int duracao; //minutos

    public Filme(String titulo, String genero, int anoLancamento, String diretor, int duracao){
        super(titulo, genero, anoLancamento); //pega da midia
        this.diretor = diretor;
        this.duracao = duracao;
    }

    public String getDiretor(){
        return diretor;
    }
    public void setDiretor(String diretor){
        this.diretor = diretor;
    }

    public int getDuracao(){
        return duracao;
    }
    public void setDuracao(int duracao){
        this.duracao = duracao;
    }

    @Override
    public String getInfo() {
        return String.format("Filme: %s | Gênero: %s | Diretor: %s | Duracão: %d min | Ano: %d ", getTitulo(), getGenero(), diretor, duracao, getAnoLancamento());
    }
}
