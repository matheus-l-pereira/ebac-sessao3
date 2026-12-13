public class Node {

    private int valor;

    private Node proximo;

    public int getValor() {
        return valor;
    }

    public Node(int valor) {
        this.valor = valor;
    }

    public Node getProximo() {
        return proximo;
    }

    public void setProximo(Node proximo) {
        this.proximo = proximo;
    }
}
