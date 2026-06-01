package cineverse.service;
import java.util.ArrayList;
import java.util.Collections;
import cineverse.model.Midia;

public class RankingService {
    private CatalogoService todasMidias;

    public RankingService(CatalogoService todasMidias){
        this.todasMidias = todasMidias;
    }
    //metodos
    public ArrayList<Midia> getRanking(){
        ArrayList<Midia> ranking = new ArrayList<>(todasMidias.listarMidias());
        Collections.sort(ranking, (a,b) -> Double.compare(b.getMediaAvaliacoes(), a.getMediaAvaliacoes()));
        return ranking;
    }

}
