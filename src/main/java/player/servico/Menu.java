package player.servico; 

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.function.Supplier;

public class Menu {
    private static class Opcao {
        final String descricao;
        final Runnable acao;

        Opcao(String descricao, Runnable acao) {
            this.descricao = descricao;
            this.acao = acao;
        }
    }

    private final Map<String, Opcao> opcoes = new LinkedHashMap<>();
    private final Scanner scanner;
    private Supplier<String> cabecalhoStatus;

    public Menu(Scanner scanner) {
        this.scanner = scanner;
    }

    // Permite exibir algo dinâmico no topo (ex: música tocando agora)
    public void definirCabecalhoStatus(Supplier<String> cabecalhoStatus) {
        this.cabecalhoStatus = cabecalhoStatus;
    }

    public void adicionarOpcao(String tecla, String descricao, Runnable acao) {
        opcoes.put(tecla, new Opcao(descricao, acao));
    }

    public void iniciar() {
        String escolha = "";

        while (!escolha.equals("0")) {
            exibirMenu();
            System.out.print("Escolha uma opção: ");
            escolha = scanner.nextLine().trim();

            if (escolha.equals("0")) {
                System.out.println("Encerrando o player...");
                break;
            }

            Opcao opcao = opcoes.get(escolha);
            if (opcao != null) {
                try {
                    opcao.acao.run();
                } catch (IllegalArgumentException | IllegalStateException e) {
                    // Exibe exatamente as mensagens prontas do PlayerService
                    System.out.println("Aviso: " + e.getMessage());
                } catch (Exception e) {
                    System.out.println("Erro inesperado: " + e.getMessage());
                }
            } else {
                System.out.println("Opção inválida. Tente novamente.");
            }
            System.out.println();
        }
    }

    private void exibirMenu() {
        System.out.println("========================================");
        if (cabecalhoStatus != null) {
            System.out.println(cabecalhoStatus.get());
            System.out.println("----------------------------------------");
        }
        for (Map.Entry<String, Opcao> entry : opcoes.entrySet()) {
            System.out.println(entry.getKey() + " - " + entry.getValue().descricao);
        }
        System.out.println("0 - Sair");
        System.out.println("========================================");
    }
}
