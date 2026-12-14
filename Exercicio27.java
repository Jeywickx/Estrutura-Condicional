package EstruturaCondicional;

import java.util.Scanner;

public class Exercicio27 {

	public static void main(String[] args) {

		double kgMorango, kgMaca, valorCompra, somaKilo, valorMorango, valorMaca, desconto;
		Scanner sc = new Scanner(System.in);
		System.out.println("Informe a quantidade em kg adquiridas do morango");
		kgMorango = sc.nextDouble();
		System.out.println("Informe a quantidade em kg adquiridas da maçã");
		kgMaca = sc.nextDouble();
		if (kgMorango > 0 && kgMorango <= 5.0) {
			valorMorango = 2.50;
			valorCompra = (kgMorango * valorMorango);
		} else if (kgMorango > 5.0) {
			valorMorango = 2.20;
			valorCompra = (kgMorango * valorMorango);
		} else {
			System.out.println("impossivel realizar a compra");
			sc.close();
			return;
		}
		if (kgMaca > 0 && kgMaca <= 5.0) {
			valorMaca = 1.80;
			valorCompra = (valorCompra + (kgMaca * valorMaca));
		} else if (kgMaca > 5.0) {
			valorMaca = 1.50;
			valorCompra = (valorCompra + (kgMaca * valorMaca));
		} else {
			System.out.println("impossivel realizar a compra");
			sc.close();
			return;
		}
		somaKilo = (kgMaca + kgMorango);

		if (somaKilo > 8.0 || valorCompra > 25.00) {
			desconto = (valorCompra * 0.1);
			valorCompra = (valorCompra - desconto);
			System.out.printf("Valor a ser pago pelo cliente: R$ %.2f\n", valorCompra);
		} else {
			System.out.printf("Valor a ser pago pelo cliente: R$ %.2f\n", valorCompra);
		}
		sc.close();
	}

}
