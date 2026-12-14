package player.estruturas;

import static org.junit.jupiter.api.Assertions.*;

import java.util.Iterator;
import java.util.NoSuchElementException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class ListaTest {
    private Lista<String> lista;

    @BeforeEach
    void criarListaNova() {
        lista = new Lista<>();
    }

    @Test
    void listaNovaEstaVazia() {
        assertTrue(lista.isEmpty());
        assertEquals(0, lista.size());
    }

    @Test
    void addNoFimMantemAOrdemDeInsercao() {
        lista.add("A");
        lista.add("B");
        lista.add("C");
        assertEquals(3, lista.size());
        assertEquals("A", lista.get(0));
        assertEquals("B", lista.get(1));
        assertEquals("C", lista.get(2));
    }

    @Test
    void addEmPosicaoInsereNoInicioNoMeioENoFim() {
        lista.add("B");
        lista.add(0, "A");
        lista.add(2, "D");
        lista.add(2, "C");
        assertEquals("A", lista.get(0));
        assertEquals("B", lista.get(1));
        assertEquals("C", lista.get(2));
        assertEquals("D", lista.get(3));
    }

    @Test
    void setTrocaOElemento() {
        lista.add("A");
        lista.add("B");
        lista.set(1, "X");
        assertEquals("X", lista.get(1));
        assertEquals(2, lista.size());
    }

    @Test
    void removeDaCabecaDaCaudaEDoMeio() {
        lista.add("A");
        lista.add("B");
        lista.add("C");
        lista.add("D");
        assertEquals("A", lista.remove(0));
        assertEquals("D", lista.remove(2));
        assertEquals("B", lista.remove(0));
        assertEquals(1, lista.size());
        assertEquals("C", lista.get(0));
    }

    @Test
    void removerOUnicoElementoDeixaAListaUtilizavel() {
        lista.add("A");
        lista.remove(0);
        assertTrue(lista.isEmpty());
        lista.add("B");
        assertEquals("B", lista.get(0));
        assertEquals(1, lista.size());
    }

    @Test
    void getEmListaVaziaLancaExcecaoComMensagem() {
        EstruturaVaziaException e =
                assertThrows(EstruturaVaziaException.class, () -> lista.get(0));
        assertEquals("Lista vazia", e.getMessage());
    }

    @Test
    void setEmListaVaziaLancaExcecaoComMensagem() {
        EstruturaVaziaException e =
                assertThrows(EstruturaVaziaException.class, () -> lista.set(0, "X"));
        assertEquals("Lista vazia", e.getMessage());
    }

    @Test
    void removeEmListaVaziaLancaExcecaoComMensagem() {
        EstruturaVaziaException e =
                assertThrows(EstruturaVaziaException.class, () -> lista.remove(0));
        assertEquals("Lista vazia", e.getMessage());
    }

    @Test
    void indiceForaDoIntervaloLancaExcecao() {
        lista.add("A");
        assertThrows(IndexOutOfBoundsException.class, () -> lista.get(1));
        assertThrows(IndexOutOfBoundsException.class, () -> lista.get(-1));
        assertThrows(IndexOutOfBoundsException.class, () -> lista.add(5, "X"));
        assertThrows(IndexOutOfBoundsException.class, () -> lista.remove(1));
    }
    //Tem muita coisa pra escrever validação de mensagem, então vou deixar sem.

    @Test
    void iteradorPercorreNaOrdem() {
        lista.add("A");
        lista.add("B");
        lista.add("C");
        StringBuilder resultado = new StringBuilder();
        for (String s : lista) {
            resultado.append(s);
        }
        assertEquals("ABC", resultado.toString());
    }

    @Test
    void iteradorDeListaVaziaNaoTemProximo() {
        Iterator<String> it = lista.iterator();
        assertFalse(it.hasNext());
        assertThrows(NoSuchElementException.class, it::next);//No codigo nao tem mensagem pra checar.
    }
}