package ex14;
import java.util.ArrayList;
import java.util.Scanner;

public class BuscaElemento {
    public static void main(String[] args) {
        ArrayList<String> cidades = new ArrayList<>();
        cidades.add("São Paulo"); 
        cidades.add("Guarulhos"); 
        cidades.add("Tokyo");
        cidades.add("Aribice");
        Scanner scanner = new Scanner(System.in);
        System.out.print("digite o nome da cidade para buscar: ");
        String busca = scanner.nextLine();
        
        if (cidades.contains(busca)) {
            int indice = cidades.indexOf(busca);
            System.out.println("A cidade '" + busca + "' foi encontrada no indice: " + indice);
        } else {
            System.out.println("A cidade '" + busca + "' não tá na lista.");
        }
        
        scanner.close();
    }
}
