public class Main {
    public static void main(String[] args) {

        Fila fila = new Fila();

        fila.enqueue(1);
        fila.enqueue(2);
        fila.enqueue(3);

        fila.dequeue();
        System.out.println(fila.front());
        System.out.println(fila.rear());
        System.out.println(fila.size());

        fila.dequeue();
        fila.dequeue();

        System.out.println(fila.isEmpty());
        System.out.println(fila.size());

        fila.enqueue(10);
        System.out.println("O inicio é: " + fila.front());
        System.out.println("O fim é: " + fila.rear());

        fila.dequeue();

        try{
            fila.front();
            fila.rear();
        }catch (IllegalStateException e){
            e.printStackTrace();
        }
    }
}
