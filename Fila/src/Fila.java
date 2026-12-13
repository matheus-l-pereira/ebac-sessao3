public class Fila {

    private No inicio;
    private No fim;
    private int tamanho;

    public int size(){
         return tamanho;
    }

    public boolean isEmpty(){
        return inicio == null;
    }

    public void enqueue(int valor){
        No no = new No(valor);
        if(isEmpty()){
            inicio = no;
            fim = no;
        } else {
            fim.setProximo(no);
            fim = no;
        }
        tamanho ++;
    }
    public int dequeue() {

        if (isEmpty()) {
            throw new IllegalStateException("Fila está vazia");
        }
        int valorRemovido = inicio.getValor();
        inicio = inicio.getProximo();
        if(inicio == null){
            fim = null;
        }
        tamanho--;
        return valorRemovido;
    }

    public int front(){
        if(isEmpty()){
            throw new IllegalStateException("Fila está vazia");
        }
        return inicio.getValor();
    }
    public int rear(){
        if(isEmpty()){
            throw new IllegalStateException("Fila está vazia");
        }
        return fim.getValor();
    }


}
