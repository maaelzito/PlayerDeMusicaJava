package player.estruturas;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Lista duplamente encadeada genérica, escrita do zero.
 * Guarda referência para a cabeça (primeiro) e para a cauda (último).
 */
public class Lista<T> implements Iterable<T> {

    private static class No<T> {
        T valor;
        No<T> anterior;
        No<T> proximo;

        No(T valor) {
            this.valor = valor;
        }
    }

    private No<T> cabeca;
    private No<T> cauda;
    private int tamanho;

    /** Adiciona no fim. Custo O(1) por causa da referência para a cauda. */
    public void add(T elemento) {
        No<T> novo = new No<>(elemento);
        if (cauda == null) {
            cabeca = novo;
            cauda = novo;
        } else {
            novo.anterior = cauda;
            cauda.proximo = novo;
            cauda = novo;
        }
        tamanho++;
    }

    /** Insere na posição i (0 a size()). Custo O(n) no pior caso. */
    public void add(int i, T elemento) {
        if (i < 0 || i > tamanho) {
            throw new IndexOutOfBoundsException("Posição inválida: " + i);
        }
        if (i == tamanho) {
            add(elemento);
            return;
        }
        No<T> atual = noEm(i);
        No<T> novo = new No<>(elemento);
        novo.proximo = atual;
        novo.anterior = atual.anterior;
        if (atual.anterior == null) {
            cabeca = novo;
        } else {
            atual.anterior.proximo = novo;
        }
        atual.anterior = novo;
        tamanho++;
    }

    /** Devolve o elemento da posição i. Custo O(n). */
    public T get(int i) {
        validar(i);
        return noEm(i).valor;
    }

    /** Troca o elemento da posição i. Custo O(n). */
    public void set(int i, T elemento) {
        validar(i);
        noEm(i).valor = elemento;
    }

    /** Remove e devolve o elemento da posição i. O(1) nas pontas, O(n) no meio. */
    public T remove(int i) {
        validar(i);
        No<T> no = noEm(i);
        if (no.anterior == null) {
            cabeca = no.proximo;
        } else {
            no.anterior.proximo = no.proximo;
        }
        if (no.proximo == null) {
            cauda = no.anterior;
        } else {
            no.proximo.anterior = no.anterior;
        }
        tamanho--;
        return no.valor;
    }

    public int size() {
        return tamanho;
    }

    public boolean isEmpty() {
        return tamanho == 0;
    }

    private void validar(int i) {
        if (isEmpty()) {
            throw new EstruturaVaziaException("Lista vazia");
        }
        if (i < 0 || i >= tamanho) {
            throw new IndexOutOfBoundsException("Posição inválida: " + i + " (tamanho " + tamanho + ")");
        }
    }

    /** Caminha a partir da ponta mais próxima da posição pedida. */
    private No<T> noEm(int i) {
        No<T> atual;
        if (i < tamanho / 2) {
            atual = cabeca;
            for (int k = 0; k < i; k++) {
                atual = atual.proximo;
            }
        } else {
            atual = cauda;
            for (int k = tamanho - 1; k > i; k--) {
                atual = atual.anterior;
            }
        }
        return atual;
    }

    /** Percorre a lista uma única vez, em O(n) no total. */
    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {
            private No<T> atual = cabeca;

            @Override
            public boolean hasNext() {
                return atual != null;
            }

            @Override
            public T next() {
                if (atual == null) {
                    throw new NoSuchElementException();
                }
                T valor = atual.valor;
                atual = atual.proximo;
                return valor;
            }
        };
    }
}