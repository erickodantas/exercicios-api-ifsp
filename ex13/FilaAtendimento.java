package ex13;
import java.util.LinkedList;

public class FilaAtendimento {
    public static void main(String[] args) {
        LinkedList<String> fila = new LinkedList<>();
        fila.addLast("João"); 
        fila.addLast("Maria"); 
        fila.addLast("José"); 
        fila.addLast("Ana"); 
        fila.addLast("Carlos");
        
        System.out.println("fila inicial: " + fila);
        System.out.println("atendendo: " + fila.removeFirst());
        System.out.println("atendendo: " + fila.removeFirst());
        
        fila.addFirst("prioridade 2 (Fernanda)");
        fila.addFirst("prioridade 1 (Roberto)");
        System.out.println("ordem final da fila: " + fila);
    }
}