package cineverse.service;

import java.util.ArrayList;
import cineverse.model.Midia;

public class CatalogoService {
    private ArrayList<Midia> catalogo;

    public CatalogoService(){
        this.catalogo = new ArrayList<>();
    }

    //metodos do catologo
    public void adicionarMidia(Midia midia){
        catalogo.add(midia);
    }
    public ArrayList<Midia> listarMidias(){
        return catalogo;
    }

    public Midia buscarTitulo(String titulo){
        for ( Midia m : catalogo){
            if(m.getTitulo().toLowerCase().contains(titulo.toLowerCase())){
                return m;
            }
        }
        return null;
    }
}
