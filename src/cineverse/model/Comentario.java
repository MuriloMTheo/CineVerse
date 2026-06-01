package cineverse.model;

public class Comentario {
    private Usuario usuario;
    private Midia midia;
    private String texto;

    public Comentario(Usuario usuario, Midia midia, String texto){
        this.usuario = usuario;
        this.midia = midia;
        this.texto = texto;
    }

    public Usuario getUsuario(){
        return usuario;
    }
    public Midia getMidia(){
        return midia;
    }
    public String getTexto(){
        return texto;
    }
    public void setTexto(String texto){
        this.texto = texto;
    }
    @Override //para conseguir aparecer os comentarios corretamente
    public String toString() {
        return String.format("[%s]: %s", usuario.getNome(), texto);
    }

}
