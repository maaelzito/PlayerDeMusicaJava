package player.main;

import java.util.Scanner;
import player.modelo.Musica;
import player.servico.PlayerService;
import player.servico.CarregadorCsv;
import player.servico.Menu;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        PlayerService player = new PlayerService();
        Menu menu = new Menu(scanner);

        // Carga inicial: lê o CSV de exemplo antes de abrir o menu
        System.out.println(CarregadorCsv.carregar("dados/exemplo.csv", player));
        System.out.println();

        // Mostra no topo do menu qual música está tocando no momento
        menu.definirCabecalhoStatus(() -> {
            Musica atual = player.musicaAtual();
            if (atual != null)
                return "TOCANDO AGORA: " + atual.descricao();
            else
                return "TOCANDO AGORA: Nenhuma Musica.";
        });

//Metodos Playlist
        menu.adicionarOpcao("1", "Adicionar música à playlist", () -> {
            System.out.print("Título: ");
            String titulo = scanner.nextLine();
            System.out.print("Artista: ");
            String artista = scanner.nextLine();
            System.out.print("Album: ");
            String album = scanner.nextLine();
            int duracao = lerInteiro(scanner, "Duração (em segundos): ");

            Musica nova = new Musica(titulo, artista, album, duracao);
            player.adicionarMusica(nova);
            System.out.println("Música adicionada com sucesso!");
        });

        menu.adicionarOpcao("2", "Remover música da playlist", () -> {
            System.out.println(player.listarPlaylist());
            int pos = lerInteiro(scanner, "Digite a posição da música para remover: ");
            Musica removida = player.removerMusica(pos);
            System.out.println("Removida: " + removida.descricao());
        });

        menu.adicionarOpcao("3", "Listar playlist", () -> {
            System.out.println(player.listarPlaylist());
        });

        menu.adicionarOpcao("4", "Ver duração total da playlist", () -> {
            int totalSeg = player.duracaoTotalSegundos();
            int min = totalSeg / 60;
            int seg = totalSeg % 60;
            System.out.printf("Duração total: %d segundos (%02d:%02d)%n", totalSeg, min, seg);
        });
// Metodos Fila
        menu.adicionarOpcao("5", "Adiciona música da playlist à fila", () -> {
            System.out.println(player.listarPlaylist());
            int pos = lerInteiro(scanner, "Digite a posição da música para enfileirar: ");
            player.enfileirar(pos);
            System.out.println("Música adicionada à fila!");
        });

        menu.adicionarOpcao("6", "Adiciona todas as musicas da playlist à fila", () -> {
            player.enfileirarTodas();
            System.out.println("Todas as músicas da playlist foram adicionadas à fila.");
        });

        menu.adicionarOpcao("7", "Tocar próxima música da fila", () -> {
            Musica tocando = player.tocarProxima();
            System.out.println("Tocando agora: " + tocando.descricao());
        });

        menu.adicionarOpcao("8", "Ver fila de reprodução", () -> {
            System.out.println(player.listarFila());
        });

//Metodos historico
        menu.adicionarOpcao("9", "Voltar para música anterior (Histórico)", () -> {
            Musica anterior = player.voltar();
            System.out.println("Voltando para: " + anterior.descricao());
        });

        menu.adicionarOpcao("10", "Ver histórico de musicas tocadas", () -> {
            System.out.println(player.listarHistorico());
        });

        menu.iniciar();
        scanner.close();
    }

//Caso o usuario digite uma string ao inves de int durante a escolha. 
    private static int lerInteiro(Scanner scanner, String mensagem) {
        while (true) {
            System.out.print(mensagem);
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println("Por favor, digite um número inteiro válido.");
            }
        }
    }
}
