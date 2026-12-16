package player.servico;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import player.modelo.Musica;

/**
 * Carga inicial de dados: lê um arquivo CSV e cadastra cada linha como uma música
 * na playlist do PlayerService.
 *
 * Formato esperado (UTF-8, separador ";", primeira linha é o cabeçalho):
 *   nome;artista;album;duracaoSegundos
 *
 * Uma linha inválida é ignorada e avisada, e não derruba a carga das demais.
 */
public class CarregadorCsv {

    private static final int NUMERO_DE_CAMPOS = 4;

    private CarregadorCsv() {
        // só métodos estáticos: não é para criar objetos desta classe
    }

    /**
     * Lê o arquivo e cadastra as músicas no player.
     * Nunca lança exceção: se algo der errado, devolve um texto explicando.
     *
     * @return resumo da carga, pronto para mostrar na tela
     */
    public static String carregar(String caminho, PlayerService player) {
        Path arquivo = Paths.get(caminho);
        int carregadas = 0;
        int ignoradas = 0;
        StringBuilder avisos = new StringBuilder();

        try (BufferedReader leitor = Files.newBufferedReader(arquivo, StandardCharsets.UTF_8)) {
            leitor.readLine();                  // pula o cabeçalho
            int numeroDaLinha = 1;
            String linha;
            while ((linha = leitor.readLine()) != null) {
                numeroDaLinha++;
                if (linha.isBlank()) {
                    continue;                   // linha em branco não conta como erro
                }
                try {
                    player.adicionarMusica(lerMusica(linha));
                    carregadas++;
                } catch (IllegalArgumentException e) {
                    ignoradas++;
                    avisos.append("  Linha ").append(numeroDaLinha)
                          .append(" ignorada: ").append(e.getMessage()).append("\n");
                }
            }
        } catch (IOException e) {
            return "Não foi possível ler o arquivo \"" + caminho + "\": " + e.getMessage();
        }

        String resumo = "Carga do CSV: " + carregadas + " música(s) carregada(s)";
        if (ignoradas > 0) {
            resumo += ", " + ignoradas + " linha(s) ignorada(s):\n" + avisos;
        } else {
            resumo += ".";
        }
        return resumo;
    }

    /** Transforma uma linha do CSV em uma Musica. Lança IllegalArgumentException se estiver inválida. */
    private static Musica lerMusica(String linha) {
        // O -1 mantém os campos vazios do fim (ex.: "Faixa;;;120" ou "Faixa;Artista;;120").
        String[] campos = linha.split(";", -1);
        if (campos.length != NUMERO_DE_CAMPOS) {
            throw new IllegalArgumentException(
                "esperava " + NUMERO_DE_CAMPOS + " campos, mas encontrei " + campos.length);
        }

        int duracao;
        try {
            duracao = Integer.parseInt(campos[3].trim());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                "a duração \"" + campos[3].trim() + "\" não é um número inteiro");
        }

        // Ordem do construtor: nome, artista, album, duração.
        // Nome em branco ou duração <= 0 fazem a própria Musica lançar IllegalArgumentException.
        return new Musica(campos[0], campos[1], campos[2], duracao);
    }
}
