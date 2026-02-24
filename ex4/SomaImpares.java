package ex4;

public class SomaImpares {

	public static void main(String[] args) {
		int[] numeros = {1, 2, 3, 4, 5, 6, 7, 8, 9, 10};
		int soma = 0;
		for(int numero : numeros) {
			if(numero % 2 != 0) {
				soma += numero;
			}
		}
		
		System.out.print("O resultado da soma dos números ímpares é: " + soma);
	}

}
