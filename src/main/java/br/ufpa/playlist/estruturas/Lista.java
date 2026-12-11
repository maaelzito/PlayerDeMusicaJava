package br.ufpa.playlist.estruturas;

import java.util.Iterator;
import java.util.NoSuchElementException;

/**
 * Lista duplamente encadeada genérica, escrita do zero.
 * Guarda referência para a cabeça (primeiro) e para a cauda (último).
 */
public class Lista<E> implements Iterable<E> {

    private static class No<E> {
        E valor;
        No<E> anterior;
        No<E> proximo;

        No(E valor) {
            this.valor = valor;
        }
    }

    private No<E> cabeca;
    private No<E> cauda;
    private int tamanho;

    /** Adiciona no fim. Custo O(1) por causa da referência para a cauda. */
    public void add(E elemento) {
        No<E> novo = new No<>(elemento);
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
    public void add(int i, E elemento) {
        if (i < 0 || i > tamanho) {
            throw new IndexOutOfBoundsException("Posição inválida: " + i);
        }
        if (i == tamanho) {
            add(elemento);
            return;
        }
        No<E> atual = noEm(i);
        No<E> novo = new No<>(elemento);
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
    public E get(int i) {
        validar(i);
        return noEm(i).valor;
    }

    /** Troca o elemento da posição i. Custo O(n). */
    public void set(int i, E elemento) {
        validar(i);
        noEm(i).valor = elemento;
    }

    /** Remove e devolve o elemento da posição i. O(1) nas pontas, O(n) no meio. */
    public E remove(int i) {
        validar(i);
        No<E> no = noEm(i);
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
        if (i < 0 || i >= tamanho) {
            throw new IndexOutOfBoundsException("Posição inválida: " + i + " (tamanho " + tamanho + ")");
        }
    }

    /** Caminha a partir da ponta mais próxima da posição pedida. */
    private No<E> noEm(int i) {
        No<E> atual;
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
    public Iterator<E> iterator() {
        return new Iterator<>() {
            private No<E> atual = cabeca;

            @Override
            public boolean hasNext() {
                return atual != null;
            }

            @Override
            public E next() {
                if (atual == null) {
                    throw new NoSuchElementException();
                }
                E valor = atual.valor;
                atual = atual.proximo;
                return valor;
            }
        };
    }
}
