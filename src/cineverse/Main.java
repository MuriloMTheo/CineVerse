package cineverse;

import cineverse.model.*;
import cineverse.service.CatalogoService;
import cineverse.ui.Menu;

public class Main {
    public static void main(String[] args) {

        CatalogoService catalogo = new CatalogoService();

        // Usuários
        Usuario murilo = new Usuario("Murilo", 21);
        Usuario gabriel = new Usuario("Gabriel", 21);
        Usuario rafael = new Usuario("Rafael", 21);

        // Séries
        Serie theOriginals = new Serie("The Originals", "Drama", 2013, 5);
        Serie legacies = new Serie("Legacies", "Fantasia", 2018, 4);
        Serie theVampireDiaries = new Serie("The Vampire Diaries", "Drama", 2009, 8);

        Filme hp1 = new Filme("Harry Potter e a Pedra Filosofal", "Fantasia", 2001, "Chris Columbus", 152);
        Filme hp2 = new Filme("Harry Potter e a Câmara Secreta", "Fantasia", 2002, "Chris Columbus", 161);
        Filme hp3 = new Filme("Harry Potter e o Prisioneiro de Azkaban", "Fantasia", 2004, "Alfonso Cuarón", 142);
        Filme hp4 = new Filme("Harry Potter e o Cálice de Fogo", "Fantasia", 2005, "Mike Newell", 157);
        Filme hp5 = new Filme("Harry Potter e a Ordem da Fênix", "Fantasia", 2007, "David Yates", 138);
        Filme hp6 = new Filme("Harry Potter e o Enigma do Príncipe","Fantasia", 2009, "David Yates", 153);
        Filme hp7 = new Filme("Harry Potter e as Relíquias da Morte Parte 1", "Fantasia", 2010, "David Yates", 146);
        Filme hp8 = new Filme("Harry Potter e as Relíquias da Morte Parte 2", "Fantasia", 2011, "David Yates", 130);

        catalogo.adicionarMidia(theOriginals);
        catalogo.adicionarMidia(legacies);
        catalogo.adicionarMidia(theVampireDiaries);
        catalogo.adicionarMidia(hp1);
        catalogo.adicionarMidia(hp2);
        catalogo.adicionarMidia(hp3);
        catalogo.adicionarMidia(hp4);
        catalogo.adicionarMidia(hp5);
        catalogo.adicionarMidia(hp6);
        catalogo.adicionarMidia(hp7);
        catalogo.adicionarMidia(hp8);

        //avaliacoes teste
        theOriginals.adicionarAvaliacao(new Avaliacao(murilo,  theOriginals, 5.0));
        theOriginals.adicionarAvaliacao(new Avaliacao(gabriel, theOriginals, 4.5));
        theOriginals.adicionarAvaliacao(new Avaliacao(rafael,  theOriginals, 4.0));

        legacies.adicionarAvaliacao(new Avaliacao(murilo,  legacies, 3.5));
        legacies.adicionarAvaliacao(new Avaliacao(gabriel, legacies, 3.0));

        theVampireDiaries.adicionarAvaliacao(new Avaliacao(rafael,  theVampireDiaries, 5.0));
        theVampireDiaries.adicionarAvaliacao(new Avaliacao(murilo,  theVampireDiaries, 4.5));

        hp1.adicionarAvaliacao(new Avaliacao(murilo,  hp1, 5.0));
        hp1.adicionarAvaliacao(new Avaliacao(gabriel, hp1, 4.5));
        hp3.adicionarAvaliacao(new Avaliacao(rafael,  hp3, 5.0));
        hp7.adicionarAvaliacao(new Avaliacao(murilo,  hp7, 4.0));
        hp8.adicionarAvaliacao(new Avaliacao(gabriel, hp8, 5.0));

        //comentarios teste
        theOriginals.adicionarComentario(new Comentario(murilo,  theOriginals, "Melhor série do universo tvdu!"));
        theOriginals.adicionarComentario(new Comentario(gabriel, theOriginals, "Rebekah é a melhor personagem da série."));
        legacies.adicionarComentario(new Comentario(rafael, legacies, "Achei fraco comparado aos anteriores."));
        theVampireDiaries.adicionarComentario(new Comentario(murilo, theVampireDiaries, "Clássico, não tem como não amar."));
        hp1.adicionarComentario(new Comentario(gabriel, hp1, "Sonserina melhor casa!"));
        hp3.adicionarComentario(new Comentario(rafael,  hp3, "Melhor filme da saga na minha opinião."));

        //favoritos teste
        murilo.favoritar(theOriginals);
        murilo.favoritar(hp3);
        gabriel.favoritar(hp1);
        rafael.favoritar(theVampireDiaries);

        // Inicia o menu
        Menu menu = new Menu(catalogo);
        menu.exibicao();
    }
}