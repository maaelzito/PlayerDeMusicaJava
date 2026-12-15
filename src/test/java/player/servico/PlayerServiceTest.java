package player.servico;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import player.modelo.Musica;

class PlayerServiceTest {

    private PlayerService service;
    private Musica a;
    private Musica b;
    private Musica c;

    @BeforeEach
    void preparar() {
        service = new PlayerService();
        a = new Musica("A", "Artista 1", "Album 1", 100);
        b = new Musica("B", "Artista 2", "Album 2", 200);
        c = new Musica("C", "Artista 3", "Album 3", 300);
    }

    // ---------- Playlist ----------

    @Test
    void playlistVaziaMostraMensagem() {
        assertEquals("A playlist está vazia.", service.listarPlaylist());
    }

    @Test
    void adicionarMusicaApareceNaPlaylist() {
        service.adicionarMusica(a);
        service.adicionarMusica(b);

        String texto = service.listarPlaylist();
        assertTrue(texto.contains("0 - " + a.descricao()));
        assertTrue(texto.contains("1 - " + b.descricao()));
    }

    @Test
    void adicionarMusicaNulaLancaExcecao() {
        assertThrows(IllegalArgumentException.class, () -> service.adicionarMusica(null));
    }

    @Test
    void removerMusicaDevolveARemovida() {
        service.adicionarMusica(a);
        service.adicionarMusica(b);

        Musica removida = service.removerMusica(0);

        assertEquals(a, removida);
        assertTrue(service.listarPlaylist().contains("0 - " + b.descricao()));
    }

    @Test
    void removerPosicaoInvalidaLancaExcecao() {
        service.adicionarMusica(a);
        assertThrows(IllegalArgumentException.class, () -> service.removerMusica(5));
        assertThrows(IllegalArgumentException.class, () -> service.removerMusica(-1));
    }

    @Test
    void removerComPlaylistVaziaLancaExcecao() {
        assertThrows(IllegalStateException.class, () -> service.removerMusica(0));
    }

    @Test
    void duracaoTotalSomaTodasAsMusicas() {
        assertEquals(0, service.duracaoTotalSegundos());
        service.adicionarMusica(a);
        service.adicionarMusica(b);
        service.adicionarMusica(c);
        assertEquals(600, service.duracaoTotalSegundos());
    }

    // ---------- Fila de reprodução ----------

    @Test
    void filaVaziaMostraMensagem() {
        assertEquals("A fila de reprodução está vazia.", service.listarFila());
    }

    @Test
    void tocarProximaSegueOrdemDaFila() {
        service.adicionarMusica(a);
        service.adicionarMusica(b);
        service.adicionarMusica(c);
        service.enfileirarTodas();

        assertEquals(a, service.tocarProxima());
        assertEquals(b, service.tocarProxima());
        assertEquals(c, service.tocarProxima());
        assertEquals(c, service.musicaAtual());
    }

    @Test
    void enfileirarPorPosicaoColocaAMusicaCerta() {
        service.adicionarMusica(a);
        service.adicionarMusica(b);
        service.enfileirar(1);

        assertEquals(b, service.tocarProxima());
    }

    @Test
    void enfileirarPosicaoInvalidaLancaExcecao() {
        service.adicionarMusica(a);
        assertThrows(IllegalArgumentException.class, () -> service.enfileirar(3));
    }

    @Test
    void tocarProximaComFilaVaziaLancaExcecao() {
        assertThrows(IllegalStateException.class, () -> service.tocarProxima());
    }

    @Test
    void listarFilaNaoConsomeAFila() {
        service.adicionarMusica(a);
        service.adicionarMusica(b);
        service.enfileirarTodas();

        String primeira = service.listarFila();
        String segunda = service.listarFila();

        assertEquals(primeira, segunda);
        assertTrue(primeira.contains("1 - " + a.descricao()));
        assertTrue(primeira.contains("2 - " + b.descricao()));
        assertEquals(a, service.tocarProxima());
    }

    // ---------- Histórico ----------

    @Test
    void musicaAtualComecaNula() {
        assertNull(service.musicaAtual());
    }

    @Test
    void historicoVazioMostraMensagem() {
        assertEquals("O histórico está vazio.", service.listarHistorico());
    }

    @Test
    void voltarRetornaAMusicaAnterior() {
        service.adicionarMusica(a);
        service.adicionarMusica(b);
        service.enfileirarTodas();
        service.tocarProxima(); // A
        service.tocarProxima(); // B

        assertEquals(a, service.voltar());
        assertEquals(a, service.musicaAtual());
    }

    @Test
    void voltarSemHistoricoLancaExcecao() {
        assertThrows(IllegalStateException.class, () -> service.voltar());

        service.adicionarMusica(a);
        service.enfileirarTodas();
        service.tocarProxima(); // só tocou a primeira, histórico continua vazio
        assertThrows(IllegalStateException.class, () -> service.voltar());
    }

    @Test
    void listarHistoricoMostraDaMaisRecenteParaAMaisAntigaSemApagar() {
        service.adicionarMusica(a);
        service.adicionarMusica(b);
        service.adicionarMusica(c);
        service.enfileirarTodas();
        service.tocarProxima(); // A
        service.tocarProxima(); // B
        service.tocarProxima(); // C (A e B vão para o histórico)

        String texto = service.listarHistorico();

        assertTrue(texto.indexOf(b.descricao()) < texto.indexOf(a.descricao()));
        assertEquals(texto, service.listarHistorico());
        assertEquals(b, service.voltar());
    }
}
