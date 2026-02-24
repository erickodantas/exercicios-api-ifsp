package ex17;

import java.util.LinkedHashSet;

public class OrdemDias {
    public static void main(String[] args) {
        LinkedHashSet<String> dias = new LinkedHashSet<>();
        dias.add("Quarta");
        dias.add("Segunda");
        dias.add("Sexta");
        
        System.out.println("dias na exata ordem que eu coloquei: " + dias);
    }
}
