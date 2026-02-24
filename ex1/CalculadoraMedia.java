package ex1;
import java.util.Scanner;

public class CalculadoraMedia {
    public static void main(String[] args) {
        
        Scanner leitor = new Scanner(System.in);
        
        System.out.print("Digite a primeira nota: ");
        int n1 = leitor.nextInt();    
        System.out.print("Digite a segunda nota: ");
        int n2 = leitor.nextInt();
        System.out.print("Digite a terceira nota: ");
        int n3 = leitor.nextInt();
        
        double media = (n1 + n2 + n3) / 3;
        
        if(media >=7) {
        	System.out.print("Sua média é: " + media + ", e você está aprovado.");
        } else if(media >= 5) {
        	System.out.print("Sua média é: " + media + ", e você está de recuperação.");
        } else {
        	System.out.print("Sua média é: " + media + ", e você está reprovado.");
        }
        
        leitor.close(); 
    }
}