package ex18;

import java.util.TreeSet;

public class OrdemNomes {
    public static void main(String[] args) {
        TreeSet<String> nomes = new TreeSet<>();
        nomes.add("Zeca");
        nomes.add("Ana");
        nomes.add("Carlos");
        nomes.add("Beatriz");
        nomes.add("Joao");
        
        System.out.println("nomes ja organizados em ordem alfabetica: " + nomes);
    }
}
