package player.estruturas;

public class Fila<T> {
    //criando no
    private static class No<T>{
        T valor;
        No<T> proximo;

        No (T valor){
            this.valor = valor;
        }

    }
//variaveis fila
private No<T> inicio;
private No<T> fim;
private int tamanho;

//Construtor removido porque só inicializava as vaiáveis com os valores padrão.

//metodos para verificar estado/elementos da fila
    public boolean isEmpty(){
        return tamanho == 0;
    }

    public int size(){
        return tamanho;
    }

    public T front(){
        if(isEmpty()){
            throw new EstruturaVaziaException("A fila esta vazia");
        }
        else {
            return inicio.valor;
        }
    }

    public T ultimo(){
            if(isEmpty()){
            throw new EstruturaVaziaException("A fila esta vazia");
        }
        else {
            return fim.valor;
        }
    }

    public void printfila(){
        if (isEmpty()){
            System.out.println("A fila esta vazia");
        }
        else {
            No<T> atual = inicio;
            while (atual != null){
                System.out.print(atual.valor + " ");
                atual = atual.proximo;
            }
            System.out.println();
        }
    }

 //metodos para editar a fila

    public void enqueue(T valor){
        No<T> novoNo = new No<>(valor);
        if(isEmpty()){
            inicio = novoNo;
            fim = novoNo;
        }
        else {
            fim.proximo = novoNo;
            fim = novoNo;
        }
        tamanho++;
    }

    public T dequeue(){
        if(isEmpty()){
            throw new EstruturaVaziaException("A fila esta vazia, nao foi possivel remover um elemento");
        }
        else {
            T valorremovido = inicio.valor;
            inicio = inicio.proximo;
            if (inicio == null){
                fim = null;
            }
            tamanho--;
            return valorremovido;
        }
    }
}
