package player.estruturas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class FilaTeste {
    private Fila<Integer> fila;

    @BeforeEach
    void criarNovaFila(){
        fila = new Fila<>();
    }

    @Test
    void checaFilaVazia(){
        assertTrue(fila.isEmpty());
    }

    @Test
    void checaOrdem(){
        int x=0; int y=1; int z=2;
        fila.enqueue(x);
        fila.enqueue(y);
        fila.enqueue(z);
        assertEquals(0, fila.dequeue());
        assertEquals(1, fila.dequeue());
        assertEquals(2, fila.dequeue());
    }

    @Test
    void testaSeFrontNaoRemove(){
        int x=0; int y=1; int z=2;
        fila.enqueue(x);
        fila.enqueue(y);
        fila.enqueue(z);
        assertEquals(0, fila.front());
        assertEquals(0, fila.front());
        assertEquals(3, fila.size());
    }

    @Test
    void dequeueFilaVazia(){
        EstruturaVaziaException exception = assertThrows(EstruturaVaziaException.class, () -> fila.dequeue());

        assertEquals("A fila está vazia, nao foi possivel remover um elemento", exception.getMessage());
    }

    @Test
    void frontFilaVazia(){
        EstruturaVaziaException exception = assertThrows(EstruturaVaziaException.class, () -> fila.front());

        assertEquals("A fila esta vazia", exception.getMessage());
    }

    @Test
    void esvaziarIgualaInicioEFim
    (){
        int x=0; int y=1; int z=2;
        fila.enqueue(x);
        fila.dequeue();
        fila.enqueue(y);
        fila.enqueue(z);
        assertEquals(1, fila.dequeue());
        assertEquals(2, fila.dequeue());
    }
}
