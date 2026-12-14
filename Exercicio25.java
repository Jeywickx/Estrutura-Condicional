package EstruturaCondicional;

import java.util.Scanner;

public class Exercicio25 {

	public static void main(String[] args) {

		int questao1, questao2, questao3, questao4, questao5, nivelSuspeita;
		Scanner sc = new Scanner(System.in);
		System.out.println("Telefonou para a vítima? \n1 - sim \n2 - não");
		questao1 = sc.nextInt();
		if (questao1 == 1 || questao1 == 2) {
			if (questao1 == 1) {
				nivelSuspeita = 1;
			} else {
				nivelSuspeita = 0;
			}
			System.out.println("Esteve no local do crime? \n1 - sim \n2 - não");
			questao2 = sc.nextInt();
		} else {
			System.out.println("Opcão inválida");
			sc.close();
			return;
		}
		if (questao2 == 1 || questao2 == 2) {
			if (questao2 == 1) {
				nivelSuspeita = nivelSuspeita + 1;
			} else {
				nivelSuspeita = nivelSuspeita + 0;
			}
			System.out.println("Mora perto da vítima? \n1 - sim \n2 - não");
			questao3 = sc.nextInt();
		} else {
			System.out.println("Opcão inválida");
			sc.close();
			return;
		}
		if (questao3 == 1 || questao3 == 2) {
			if (questao3 == 1) {
				nivelSuspeita = nivelSuspeita + 1;
			} else {
				nivelSuspeita = nivelSuspeita +0;
			}
			System.out.println("Devia para a vítima? \n1 - sim \n2 - não");
			questao4 = sc.nextInt();
		} else {
			System.out.println("Opcão inválida");
			sc.close();
			return;
		}
		if (questao4 == 1 || questao4 == 2) {
			if (questao4 == 1) {
				nivelSuspeita = nivelSuspeita + 1;
			} else {
				nivelSuspeita = nivelSuspeita + 0;
			}
			System.out.println("Já trabalhou com a vítima? \n1 - sim \n2 - não");
			questao5 = sc.nextInt();
		} else {
			System.out.println("Opcão inválida");
			sc.close();
			return;
		}
		if (questao5 == 1 || questao5 == 2) {
			if (questao5 == 1) {
				nivelSuspeita = nivelSuspeita + 1;
			} else {
				nivelSuspeita = nivelSuspeita + 0;
			}
		} else {
			System.out.println("Opcão inválida");
			sc.close();
			return;
		}
		if (nivelSuspeita == 2) {
			System.out.println("Pessoa classificada como suspeita");
		} else if (nivelSuspeita == 3 || nivelSuspeita == 4) {
			System.out.println("Pessoa classificada como cúmplice");
		} else if (nivelSuspeita == 5) {
			System.out.println("Pessoa classificada como assassino");
		} else {
			System.out.println("Pessoa inocente");
		}

		sc.close();


	}

}
