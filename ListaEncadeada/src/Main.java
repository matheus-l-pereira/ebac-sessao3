public class Main {
    public static void main(String[] args) {
        ListaEncadeada lista = new ListaEncadeada();

        lista.printList();

        lista.push(new Node(1));
        lista.push(new Node(2));
        lista.push(new Node(3));

        lista.printList();

        lista.insert(1,new Node(20));

        lista.printList();
    }
}
