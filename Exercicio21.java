package EstruturaCondicional;

import java.util.Scanner;

public class Exercicio21 {

	public static void main(String[] args) {

		double valorSaque, resto, restoReal;
		int quantidadeNotas, notas1, notas5, notas10, notas50, notas100;
		Scanner sc = new Scanner(System.in);
		System.out.println("Informe o valor de saque");
		valorSaque = sc.nextInt();
		if (valorSaque >= 10 && valorSaque <= 600) {
			quantidadeNotas = (int) valorSaque / 100;
			notas100 = quantidadeNotas;
			restoReal = valorSaque - (notas100 * 100);
			resto = (int) (restoReal / 50);
			if (notas100 > 0) {
				System.out.println(notas100 + " notas de 100 $");
			}
			if (restoReal / 50 > 0 || restoReal / 10 > 0 || restoReal / 5 > 0 || restoReal / 1 > 0) {
				notas50 = (int) resto;
				restoReal = restoReal - (notas50 * 50);
				resto = (restoReal / 10);
				if (notas50 > 0) {
					System.out.println(notas50 + " notas de 50 $");
				}
				if (resto > 0) {
					notas10 = (int) resto;
					restoReal = restoReal - (notas10 * 10);
					resto = (restoReal / 5);
					if (notas10 > 0) {
						System.out.println(notas10 + " notas de 10 $");
					}
					if (resto > 0) {
						notas5 = (int) resto;
						restoReal = restoReal - (notas5 * 5);
						resto = (restoReal / 1);
						if (notas5 > 0) {
							System.out.println(notas5 + " notas de 5 $");
						}
						if (resto > 0) {
							notas1 = (int) resto;
							if (notas1 > 0) {
								System.out.println(notas1 + " notas de 1 $");
							}
						}
					}
				}
			}
		} else {
			System.out.println("O valor mínimo de saque é de 10 reais e o máximo de 600 reais");
		}
		sc.close();
	}
}