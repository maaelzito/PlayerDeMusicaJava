package player.modelo;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

class MusicaTeste {

    @Test
    void musicaValidaGuardaOsDados() {
        Musica m = new Musica("Imagine", "John Lennon", "Imagine", 183);
        assertEquals("Imagine", m.getNome());
        assertEquals("John Lennon", m.getArtista());
        assertEquals("Imagine", m.getAlbum());
        assertEquals(183, m.getDuracaoSegundos());
    }

    @Test
    void descricaoMostraNomeArtistaEAlbum() {
        Musica m = new Musica("Imagine", "John Lennon", "Imagine", 183);
        assertEquals("Imagine - John Lennon em: Imagine", m.descricao());
    }

    @Test
    void musicaPodeSerUsadaComoArquivoAudio() {
        // Polimorfismo: a variável é do tipo pai, o objeto é uma Musica.
        ArquivoAudio a = new Musica("Imagine", "John Lennon", "Imagine", 183);
        assertEquals("Imagine", a.getNome());
        assertEquals("Imagine - John Lennon em: Imagine", a.descricao());
    }

    @Test
    void artistaNuloOuEmBrancoViraDesconhecido() {
        Musica nulo = new Musica("Faixa", null, "Album", 100);
        Musica branco = new Musica("Faixa", "   ", "Album", 100);
        assertEquals("artista desconhecido", nulo.getArtista());
        assertEquals("artista desconhecido", branco.getArtista());
    }

    @Test
    void albumNuloOuVazioViraDesconhecido() {
        Musica nulo = new Musica("Faixa", "Artista", null, 100);
        Musica vazio = new Musica("Faixa", "Artista", "", 100);
        assertEquals("album desconhecido", nulo.getAlbum());
        assertEquals("album desconhecido", vazio.getAlbum());
    }

    @Test
    void artistaEAlbumTemOsEspacosDasPontasRemovidos() {
        Musica m = new Musica("Faixa", "  John Lennon ", " Imagine  ", 100);
        assertEquals("John Lennon", m.getArtista());
        assertEquals("Imagine", m.getAlbum());
    }

    @Test
    void nomeEmBrancoLancaExcecaoComMensagem() {
        IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class,
                () -> new Musica("", "Artista", "Album", 100));
        assertEquals("Erro: O nome do arquivo não pode estar em branco.", e1.getMessage());

        IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class,
                () -> new Musica("   ", "Artista", "Album", 100));
        assertEquals("Erro: O nome do arquivo não pode estar em branco.", e2.getMessage());
    }

    @Test
    void duracaoZeroOuNegativaLancaExcecaoComMensagem() {
        IllegalArgumentException e1 = assertThrows(IllegalArgumentException.class,
                () -> new Musica("Faixa", "Artista", "Album", 0));
        assertEquals("Erro: A duração do áudio deve ser ao menos 1 segundo.", e1.getMessage());

        IllegalArgumentException e2 = assertThrows(IllegalArgumentException.class,
                () -> new Musica("Faixa", "Artista", "Album", -5));
        assertEquals("Erro: A duração do áudio deve ser ao menos 1 segundo.", e2.getMessage());
    }
}
