package player.estruturas;

//Quero deixar claro que esta é uma PILHA ENCADEADA, então não é necessário implementar o método de redimensionamento, pois a pilha não tem um tamanho fixo e funciona através de nós encadeados, ao invés de um array.
public class Pilha <E> {
    //Nó da pilha, que contém o elemento e a referência para o próximo nó:
    private class No{
        E elemento;
        No proximo;
        public No (E elemento){
            this.elemento = elemento;
            this.proximo = null;
        }
    }

    private No topo;
    private int tamanho;

    public void push(E elemento){
        No novoNo = new No(elemento);
        novoNo.proximo = topo;
        topo = novoNo;
        tamanho++;
    }

    public E pop(){
        if(isEmpty()){
            throw new EstruturaVaziaException("A pilha está vazia");
        }
        No saida = new No(topo.elemento);
        topo = topo.proximo;
        tamanho--;
        return saida.elemento;
    }

    public E top(){
        return topo.elemento;
    }

    public int tamanho(){
        return tamanho;
    }

    public boolean isEmpty(){
        return (tamanho == 0);
    }
}