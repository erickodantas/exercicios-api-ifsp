package ex11;
import java.util.ArrayList;

public class ListaTarefas {
    public static void main(String[] args) {
        ArrayList<String> tarefas = new ArrayList<>();
        tarefas.add("Estudar Java");
        tarefas.add("Fazer exercicios da faculdade");
        tarefas.add("Revisar api");
        System.out.println("Lista de tarefas inicial:");
        System.out.println(tarefas);
        tarefas.remove(0); 
        
        System.out.println("\nLista de tarefas depois da remocao:");
        for (String tarefa : tarefas) {
            System.out.println("- " + tarefa);
        }
    }
}