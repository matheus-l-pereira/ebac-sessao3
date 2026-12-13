
public class Pilha {

    public int[] pilha;
    public int topo;

    public Pilha(){
        pilha = new int[10];
        this.topo = -1; // a pilha está vazia a posicao -1 é a posicao antes do 0

    }

    public void push(int valor){
        if(this.topo < this.pilha.length-1){
            this.topo++;
            this.pilha[this.topo] = valor;
        }
    }

    public int top(){
        if(isEmpty()){
            throw new RuntimeException("Pilha vazia");
        }
        return pilha[topo];
    }

    public boolean isEmpty(){
        if(topo == -1){
            return true;
        }
        return false;
    }
    public int pop(){
        if(isEmpty()){
            throw new RuntimeException("Pilha vazia");
        }
        int e;
        e= pilha[topo];
        topo--;
        return e;
    }

    public int size(){
        return topo + 1;
    }

}
