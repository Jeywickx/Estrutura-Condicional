package EstruturaCondicional;

import java.util.Scanner;

public class Exercicio22 {

	public static void main(String[] args) {
		
		int numero;
		Scanner sc = new Scanner(System.in);
		System.out.println("Informe um número inteiro");
		numero = sc.nextInt();
		
		if (numero % 2 == 0) {
			System.out.println("O número informado é par");
		} else {
			System.out.println("O número informado é impar");
		}
		
		sc.close();
	}

}
