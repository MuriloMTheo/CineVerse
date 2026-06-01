package cineverse.model;

public class Serie extends Midia{
    private int temporadas;

    public Serie(String titulo, String genero, int anoLancamento, int temporadas){
        super(titulo, genero, anoLancamento); //pega da midia
        this.temporadas = temporadas;
    }

    public int getTemporadas(){
        return temporadas;
    }
    public void setTemporadas(int temporadas){
        this.temporadas = temporadas;
    }

    @Override
    public String getInfo() {
        return String.format("Serie: %s | Gênero: %s | Temporadas: %d | Ano: %d ", getTitulo(), getGenero(), temporadas, getAnoLancamento());
    }
}
