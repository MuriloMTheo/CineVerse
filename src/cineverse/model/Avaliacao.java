package cineverse.model;

public class Avaliacao {
    private Usuario usuario;
    private Midia midia;
    private double nota;

    public Avaliacao(Usuario usuario, Midia midia, double nota){
        this.usuario = usuario;
        this.midia = midia;
        this.nota = nota;
    }
    public Usuario getUsuario(){
        return usuario;
    }
    public Midia getMidia(){
        return midia;
    }
    public double getNota(){
        return nota;
    }
    public void setNota(double nota){
        this.nota = nota;
    }
}
