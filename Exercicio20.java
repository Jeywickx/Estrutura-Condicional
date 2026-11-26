package EstruturaCondicional;

import java.util.Scanner;

public class Exercicio20 {

	public static void main(String[] args) {
		
		double nota1, nota2, nota3, media;
		Scanner sc = new Scanner(System.in);
		System.out.println("Informe sua primeira nota");
		nota1 = sc.nextDouble();
		System.out.println("Informe sua segunda nota");
		nota2 = sc.nextDouble();
		System.out.println("Informe sua terceira nota");
		nota3 = sc.nextDouble();
		media = (nota1 + nota2 + nota3) / 3;
		if (media == 10 ) {
			System.out.println("Aprovado com distinção " + media);
		} else if (media >= 7 ) {
			System.out.println("Aluno aprovado " + media);
		} else {
			System.out.println("Aluno reprovado " + media);
		}
	}

}
