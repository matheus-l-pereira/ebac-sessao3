public class ListaEncadeada {

    private Node inicio;
    private Node fim;
    private int tamanho;

    public int size() {
        return tamanho;
    }

    public boolean isEmpty() {
        return inicio == null;
    }

    public void push(Node node) {
        node.setProximo(null);
        if (isEmpty()) {
            inicio = node;
            fim = node;
        } else {
            fim.setProximo(node);
            fim = node;
        }
        tamanho++;
    }

    public void printList() {
        if (isEmpty()) {
            System.out.println("A lista está vazia!");
            return;
        }
        for (Node atual = inicio; atual != null; atual = atual.getProximo()) {
            System.out.print(atual.getValor());
            if (atual.getProximo() != null) {
                System.out.print("->");
            }
        }
        System.out.println();
    }

    public Node elementAt(int index){
        if(index < 0 || index >= tamanho){
            throw new IndexOutOfBoundsException("O índice é inválido!");
        }
        Node atual = inicio;
        for(int i = 0; i <= index-1; i++){
            atual = atual.getProximo();
        }
        return atual;
    }
    public Node pop(){
        Node noRemovido;
        if(isEmpty()){
            throw new IllegalStateException("A lista está vazia!");
        } else if (tamanho == 1) {
            noRemovido = fim;
            fim = null;
            inicio = null;
        } else {
        noRemovido = fim;
        Node novoFim = elementAt(tamanho - 2);
        fim = novoFim;
        fim.setProximo(null);
        }
        tamanho--;
        return noRemovido;
    }

    public void insert(int index, Node node){
        if(index < 0 || index > tamanho) {
            throw new IndexOutOfBoundsException("O índice é inválido!");
        }else if (index == 0){
            if(tamanho == 0){
                inicio = node;
                fim = node;
                node.setProximo(null);
                tamanho++;
            }else {
                node.setProximo(inicio);
                inicio = node;
                tamanho++;
            }

        }else if (index == tamanho){
            push(node);
        }else{
            Node noAnterior = elementAt(index - 1);
            node.setProximo(noAnterior.getProximo());
            noAnterior.setProximo(node);
            tamanho++;
        }
    }
    public void remove(int index){
        if(index < 0 || index >= tamanho) {
            throw new IndexOutOfBoundsException("O índice é inválido!");
        }else if (index == 0){
            if(tamanho == 1){
                inicio = null;
                fim = null;
                tamanho--;
            }else {
                inicio = inicio.getProximo();
                tamanho--;
            }

        }else if (index == tamanho - 1){
            pop();
        }else{
            Node noAnterior = elementAt(index - 1);
            noAnterior.setProximo(noAnterior.getProximo().getProximo());
            tamanho--;
        }
    }
}
