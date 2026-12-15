package player.servico;

import player.estruturas.Fila;
import player.estruturas.Lista;
import player.estruturas.Pilha;
import player.modelo.Musica;

/**
 * Camada de serviço do player: guarda as estruturas e as regras de negócio.
 * O menu só chama estes métodos e mostra o resultado na tela.
 *
 * Erros de uso (posição inválida, fila vazia...) viram IllegalArgumentException
 * ou IllegalStateException com mensagem pronta para o menu exibir.
 */
public class PlayerService {

    private final Lista<Musica> playlist = new Lista<>();   // todas as músicas cadastradas
    private final Fila<Musica> fila = new Fila<>();         // próximas a tocar (FIFO)
    private final Pilha<Musica> historico = new Pilha<>();  // já tocadas (a última fica no topo)
    private Musica atual;                                   // música tocando agora

    // ---------- Playlist (Lista) ----------

    /** Adiciona uma música no fim da playlist. O(1). */
    public void adicionarMusica(Musica musica) {
        if (musica == null) {
            throw new IllegalArgumentException("Música inválida.");
        }
        playlist.add(musica);
    }

    /** Remove a música da posição indicada (começa em 0) e devolve ela. */
    public Musica removerMusica(int posicao) {
        validarPosicao(posicao);
        return playlist.remove(posicao);
    }

    /** Devolve a playlist numerada, uma música por linha. Percorre uma vez só: O(n). */
    public String listarPlaylist() {
        if (playlist.isEmpty()) {
            return "A playlist está vazia.";
        }
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (Musica m : playlist) {
            sb.append(i).append(" - ").append(m.descricao()).append("\n");
            i++;
        }
        return sb.toString();
    }

    /** Soma a duração de todas as músicas da playlist, em segundos. */
    public int duracaoTotalSegundos() {
        int total = 0;
        for (Musica m : playlist) {
            total += m.getDuracaoSegundos();
        }
        return total;
    }

    // ---------- Fila de reprodução (Fila) ----------

    /** Coloca no fim da fila a música da playlist que está na posição indicada. */
    public void enfileirar(int posicao) {
        validarPosicao(posicao);
        fila.enqueue(playlist.get(posicao));
    }

    /** Coloca todas as músicas da playlist na fila, na ordem em que estão. */
    public void enfileirarTodas() {
        for (Musica m : playlist) {
            fila.enqueue(m);
        }
    }

    /** Toca a próxima da fila. A que estava tocando vai para o histórico. O(1). */
    public Musica tocarProxima() {
        if (fila.isEmpty()) {
            throw new IllegalStateException("A fila de reprodução está vazia.");
        }
        if (atual != null) {
            historico.push(atual);
        }
        atual = fila.dequeue();
        return atual;
    }

    /** Devolve a fila em ordem, sem tirar ninguém dela. */
    public String listarFila() {
        if (fila.isEmpty()) {
            return "A fila de reprodução está vazia.";
        }
        StringBuilder sb = new StringBuilder();
        int n = fila.size();
        // tira cada música da frente, anota e coloca no fim; depois de n voltas a fila fica como estava
        for (int i = 0; i < n; i++) {
            Musica m = fila.dequeue();
            sb.append(i + 1).append(" - ").append(m.descricao()).append("\n");
            fila.enqueue(m);
        }
        return sb.toString();
    }

    // ---------- Histórico (Pilha) ----------

    /** Volta para a última música tocada (topo do histórico). */
    public Musica voltar() {
        if (historico.isEmpty()) {
            throw new IllegalStateException("Não há música anterior no histórico.");
        }
        atual = historico.pop();
        return atual;
    }

    /** Devolve o histórico da mais recente para a mais antiga, sem apagar nada. */
    public String listarHistorico() {
        if (historico.isEmpty()) {
            return "O histórico está vazio.";
        }
        StringBuilder sb = new StringBuilder();
        Pilha<Musica> auxiliar = new Pilha<>();
        // desempilha mostrando...
        while (!historico.isEmpty()) {
            Musica m = historico.pop();
            sb.append("- ").append(m.descricao()).append("\n");
            auxiliar.push(m);
        }
        // ...e empilha de volta para manter a ordem original
        while (!auxiliar.isEmpty()) {
            historico.push(auxiliar.pop());
        }
        return sb.toString();
    }

    // ---------- Estado atual ----------

    /** Música tocando agora, ou null se nenhuma começou a tocar. */
    public Musica musicaAtual() {
        return atual;
    }

    // ---------- Auxiliar ----------

    private void validarPosicao(int posicao) {
        if (playlist.isEmpty()) {
            throw new IllegalStateException("A playlist está vazia.");
        }
        if (posicao < 0 || posicao >= playlist.size()) {
            throw new IllegalArgumentException(
                "Posição inválida: " + posicao + " (use de 0 a " + (playlist.size() - 1) + ").");
        }
    }
}