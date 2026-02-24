package ex3;
import java.util.Random;
import java.util.Scanner;

public class AdivinheNumero {

	public static void main(String[] args) {
		Random gerador = new Random();
		int numeroAleatorio = gerador.nextInt(100) + 1;
		Scanner leitor = new Scanner(System.in);
		int numeroTentativa = 0;
		boolean sucesso = false;
		int num;
		
		while(!sucesso) {
			System.out.print("Digite um número: ");
			num = leitor.nextInt();
			numeroTentativa++;
			if(num > numeroAleatorio) {
				System.out.println("Muito alto");
			} else if(num < numeroAleatorio) {
				System.out.println("Muito baixo");
			} else {
				System.out.print("Você acertou! Depois de " + numeroTentativa + " tentativas");
				sucesso = true;
			}
		}
		
		leitor.close();

	}

}
