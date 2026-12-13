package EstruturaCondicional;

import java.util.Scanner;

public class Exercicio24 {

	public static void main(String[] args) {

		double numero1, numero2, resultado;
		int usuario;
		String paridade, sinal, tipo;
		Scanner sc = new Scanner(System.in);
		System.out.println("Informe um número");
		numero1 = sc.nextDouble();
		System.out.println("Informe outro número");
		numero2 = sc.nextDouble();
		System.out.println("Informe qual operação deseja realizar: \n1 - Soma \n2 - Subtração \n3 - Multiplicação \n4 - Divisão" );
		usuario = sc.nextInt();
		if (usuario == 1) {
			resultado = (numero1 + numero2);
		} else if (usuario == 2) {
			resultado = (numero1 - numero2);
		} else if (usuario == 3) {
			resultado = (numero1 * numero2);
		} else if (usuario == 4) {
			if (numero2 != 0) {
				resultado = (numero1 / numero2);
			} else {
				System.out.println("Operação impossivel o divisor infomado foi 0");
				sc.close();
				return;
			}
		} else {
			System.out.println("Operação inválida");
			sc.close();
			return;
		}
		if (resultado == Math.round(resultado)) {
			if (resultado % 2 == 0) {
				paridade = "par";
			} else {
				paridade = "ímpar";
			}
			tipo = "inteiro";
		} else {
			tipo = "decimal";
			paridade = "com paridade não aplicável";
		}
		
		if (resultado > 0) {
			sinal = "positivo";
		} else if (resultado < 0) {
			sinal = "negativo";
		} else {
			sinal = "neutro";
		}
		
		System.out.println("O resultado da operação foi " + resultado + " e alem de ser um número " + paridade + " ele é " + sinal + " e " + tipo);
		sc.close();
	}
}

