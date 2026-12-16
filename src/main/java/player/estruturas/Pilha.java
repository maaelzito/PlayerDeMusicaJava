package player.estruturas;

//Quero deixar claro que esta é uma PILHA ENCADEADA, então não é necessário implementar o método de redimensionamento, pois a pilha não tem um tamanho fixo e funciona através de nós encadeados, ao invés de um array.
public class Pilha <T> {
    //Nó da pilha, que contém o elemento e a referência para o próximo nó:
    private static class No<T>{
        T elemento;
        No<T> proximo;
        public No(T elemento){
            this.elemento = elemento;
            this.proximo = null;
        }
    }

    private No<T> topo;
    private int tamanho;

    public void push(T elemento){
        No<T> novoNo = new No<>(elemento);
        novoNo.proximo = topo;
        topo = novoNo;
        tamanho++;
    }

    public T pop(){
        if(isEmpty()){
            throw new EstruturaVaziaException("A pilha está vazia");
        }
        No<T> saida = new No<>(topo.elemento);
        topo = topo.proximo;
        tamanho--;
        return saida.elemento;
    }

    public T top(){
        if(isEmpty()){
            throw new EstruturaVaziaException("A pilha está vazia");
        }
        return topo.elemento;
    }

    public int tamanho(){
        return tamanho;
    }

    public boolean isEmpty(){
        return (tamanho == 0);
    }
}