package player.estruturas;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class PilhaTeste {
    private Pilha<Integer> pilha;
    
    @BeforeEach
    void criarNovaPilha(){
        pilha = new Pilha<>();
    }
    @Test
    void adicionaDepoisTiraDaPilha(){
        int x = 5; int y = 2; int z = 4;
        pilha.push(x); pilha.push(y); pilha.push(z);
        assertEquals(4, pilha.pop());
        assertEquals(2, pilha.pop());
        assertEquals(5, pilha.pop());
    }
    @Test
    void topNaoRemove(){
        int x = 5; int y = 2; int z = 4;
        pilha.push(z); pilha.push(x); pilha.push(y);
        assertEquals(2, pilha.top());
        assertEquals(2, pilha.top());        
    }
    @Test
    void checaPilhaVazia(){
        assertTrue(pilha.isEmpty());
    }
    @Test
    void popPilhaVazia(){
        EstruturaVaziaException exception = assertThrows(EstruturaVaziaException.class, () -> pilha.pop());
        
        assertEquals("A pilha está vazia", exception.getMessage());
    }
    @Test
    void topPilhaVazia(){
        EstruturaVaziaException exception = assertThrows(EstruturaVaziaException.class, () -> pilha.top());
        
        assertEquals("A pilha está vazia", exception.getMessage());
    }
    @Test
    void esvaziaPilha(){
        int x = 3;
        pilha.push(x);
        pilha.pop();
        assertTrue(pilha.isEmpty());
    }
    @Test
    void tamanho(){
        int x = 5; int y = 2; int z = 4;
        pilha.push(z); pilha.push(x); pilha.push(y);
        assertEquals(3, pilha.tamanho());       
    }
}
