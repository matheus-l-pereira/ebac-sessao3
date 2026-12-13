import java.sql.Array;

public class Main {

    public static void main(String[] args) {
        Pilha p = new Pilha();

        p.push(10);
        p.push(20);
        p.push(20);
        p.push(50);
        p.push(40);

        System.out.println(p.top());
        System.out.println(p.size());
    }
}
