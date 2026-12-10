package EstruturaCondicional;

import java.util.Scanner;

public class Exercicio23 {

	public static void main(String[] args) {
		
		double numero;
		Scanner sc = new Scanner(System.in);
		System.out.println("Informe um número");
		numero = sc.nextDouble();
		
		if (numero == Math.round(numero)) {
			System.out.println("Número informado é inteiro");
		} else {
			System.out.println("Número informado é décimal");
		}
		
		sc.close();

	}

}
