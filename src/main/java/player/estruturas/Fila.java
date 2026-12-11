package player.estruturas;

public class Fila <T>{
    //criando no
    private class No{
        T valor;
        No proximo;

        No (T valor){
            this.valor = valor;
        }

    }
//variaveis fila
private No inicio;
private No fim;
private int tamanho;

    //construtor 
    public Fila(){
        inicio = null;
        fim = null;
        tamanho = 0;
    }
//metodos para verificar estado/elementos da fila
    public boolean estavazia(){
        return tamanho == 0;
    }

    public int tamanho(){
        return tamanho;
    }

    public T frente(){
        if(estavazia()){
            throw new EstruturaVaziaException("A fila esta vazia");
        }
        else {
            return inicio.valor;
        }
    }

    public T ultimo(){
            if(estavazia()){
            throw new EstruturaVaziaException("A fila esta vazia");
        }
        else {
            return fim.valor;
        }
    }

    public void printfila(){
        if (estavazia()){
            System.out.println("A fila esta vazia");
        }
        else {
            No atual = inicio;
            while (atual != null){
                System.out.print(atual.valor + " ");
                atual = atual.proximo;
            }
            System.out.println();
        }
    }

 //metodos para editar a fila   

    public void adicionar(T valor){
        No novoNo = new No(valor);
        if(estavazia()){
            inicio = novoNo;
            fim = novoNo;
        }
        else {
            fim.proximo = novoNo;
            fim = novoNo;
        }
        tamanho++;
    }

    public T remover(){
        if(estavazia()){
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
