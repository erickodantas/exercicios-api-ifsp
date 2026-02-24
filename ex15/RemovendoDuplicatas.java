package ex15;

import java.util.ArrayList;
import java.util.HashSet;

public class RemovendoDuplicatas {
    public static void main(String[] args) {
        ArrayList<Integer> comDuplicatas = new ArrayList<>();
        comDuplicatas.add(1);
        comDuplicatas.add(2);
        comDuplicatas.add(2);
        comDuplicatas.add(3);
        
        HashSet<Integer> semDuplicatas = new HashSet<>(comDuplicatas);
        
        System.out.println("lista limpa sem os numeros repetidos: " + semDuplicatas);
    }
}