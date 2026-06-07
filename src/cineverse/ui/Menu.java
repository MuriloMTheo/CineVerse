package cineverse.ui;
import cineverse.model.Comentario;
import cineverse.service.CatalogoService;
import cineverse.service.RankingService;

import java.util.InputMismatchException;
import java.util.Scanner;//pega o click/input do mouse
import cineverse.model.Midia;

public class Menu {
    private Scanner scanner;
    private CatalogoService catalogo;
    private RankingService rankingService;

    public Menu(CatalogoService catalogo) {
        this.catalogo = catalogo;
        this.scanner = new Scanner(System.in);
        this.rankingService = new RankingService(catalogo);
    }

    //metodos
    public void exibicao() {
        int choice;
        do {
            System.out.print("""
                    === CineVerse ===
                    1. Listar mídias
                    2. Buscar por título
                    3. Ver ranking
                    0. Sair
                    """);
            System.out.print("Escolha: ");
            try {
                    choice = scanner.nextInt();
                    switch (choice) {
                        case 1:
                            System.out.println("\n=== Catálogo ===");
                            for (Midia m : catalogo.listarMidias()) {
                                System.out.println(m.getInfo());
                                System.out.printf("Avaliação média: %.1f\n", m.getMediaAvaliacoes());
                                System.out.println("---");
                            }
                            break;

                        case 2:
                            System.out.print("Digite o título: ");
                            scanner.nextLine();
                            String titulo = scanner.nextLine();
                            Midia encontrada = catalogo.buscarTitulo(titulo);

                            if (encontrada != null) {
                                System.out.println(encontrada.getInfo());
                                for (Comentario c : encontrada.getComentarios()) {
                                    System.out.println(c);
                                }
                                System.out.printf("Avaliação média: %.1f\n", encontrada.getMediaAvaliacoes());
                            } else {
                                System.out.println("Mídia não encontrada!");
                            }
                            break;

                        case 3:
                            System.out.println("\n=== Ranking ===");
                            int posicao = 1;
                            for (Midia m : rankingService.getRanking()) {
                                System.out.printf("%dº %s - Média: %.1f\n", posicao, m.getTitulo(), m.getMediaAvaliacoes());
                                posicao++;
                            }
                            break;
                        case 0:
                            System.out.println("Saindo do sistema.");
                            break;
                        default:
                            System.out.println("Opção inválida!");
                    }
                } catch (InputMismatchException e) {
                    System.out.println("Digite apenas números!");
                    scanner.nextLine();
                    choice = -1; }
            } while (choice != 0);
        }
}
