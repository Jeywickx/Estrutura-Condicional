package EstruturaCondicional;

import java.util.Scanner;

public class Exercicio26 {

	public static void main(String[] args) {

		double G = 2.50, A = 1.90, litros, descontoLitro;
		char tipoCombustivel;
		Scanner sc = new Scanner(System.in);
		System.out.println("Informe quantos litros você abasteceu");
		litros = sc.nextDouble();
		if (litros == 0 || litros < 0) {
			System.out.println("Não é possivel realizar o abastecimento");
			sc.close();
			return;
		}
		System.out.println("Informe qual tipo de combustível você usou \nG - Gasolina \nA - Álcool");
		tipoCombustivel = sc.next().charAt(0);
		if (tipoCombustivel == 'a' || tipoCombustivel == 'A' || tipoCombustivel == 'g' || tipoCombustivel == 'G' ) {
			if (tipoCombustivel == 'A' || tipoCombustivel == 'a') {
				if (litros > 0 && litros <= 20) {
					descontoLitro = A * 0.03;
					A = (A - descontoLitro);
					System.out.printf("Valor a ser pago pelo cliente: R$ %.2f\n", litros*A);
				} else if (litros > 20) {
					descontoLitro = A * 0.05;
					A = (A - descontoLitro);
					System.out.printf("Valor a ser pago pelo cliente: R$ %.2f\n", litros*A);
				}
			} else if (litros > 0 && litros <= 20) {
				descontoLitro = G * 0.04;
				G = (G - descontoLitro);
				System.out.printf("Valor a ser pago pelo cliente: R$ %.2f\n", litros*G);
			} else if (litros > 20) {
				descontoLitro = G * 0.06;
				G = (G - descontoLitro);
				System.out.printf("Valor a ser pago pelo cliente: R$ %.2f\n", litros*G);
			}
		} else {
			System.out.println("Tipo de combustivel inválido");
			sc.close();
			return;
		}
		sc.close();


	}

}
