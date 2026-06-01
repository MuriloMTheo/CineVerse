package cineverse.model;
import java.time.LocalDateTime;
import java.util.ArrayList;

public class Usuario {
    private String nome;
    private int idade;
    private LocalDateTime dataCadastro;
    private ArrayList<Midia> favoritos; //vai englobar qualquer midia declarada no projeto

    public Usuario(String nome, int idade ){
        this.nome = nome;
        this.idade = idade;
        this.dataCadastro = LocalDateTime.now();
        this.favoritos = new ArrayList<>();
    }

    public String getNome(){
        return nome;
    }
    public void setNome(String nome){
        this.nome = nome;
    }
    public int getIdade(){
        return idade;
    }
    public void setIdade(int idade){
        this.idade = idade;
    }
    //metodos para o user favoritar ou desfavoritar filmes e séries
    public void favoritar(Midia midia){
        favoritos.add(midia);
    }
    public void desfavoritar(Midia midia){
        favoritos.remove(midia);
    }

}
