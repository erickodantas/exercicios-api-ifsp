package ex12;
import java.util.ArrayList;
import java.util.Collections;

public class OrdenandoNumeros {
    public static void main(String[] args) {
        ArrayList<Integer> numeros = new ArrayList<>();
        numeros.add(45);
        numeros.add(12);
        numeros.add(89);
        numeros.add(1);
        numeros.add(33);
        numeros.add(76);
        numeros.add(2);
        numeros.add(99);
        numeros.add(14);
        numeros.add(50);
        
        System.out.println("Numeros na ordem original: " + numeros);
        Collections.sort(numeros);
        System.out.println("Numeros ordenados: " + numeros);
    }
}