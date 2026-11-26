package EstruturaCondicional;

import java.util.Scanner;

public class Exercicio19 {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		int numero, centena, dezena, unidade;
		String dezen, centen, uni;
		System.out.println("Infome um número inteiro menor que 1000");
		numero = sc.nextInt();
		centena = numero/100;
		dezena = (numero%100)/10;
		unidade = numero%10;
		
		if (dezena >=2) {
				dezen = "dezenas";
		} else {
				dezen = "dezena";
		}
		
		if (centena >= 2) {
			centen = "centenas";
		} else {
			centen = "centena";
		}
		
		if (unidade >= 2) {
			uni = "unidades";
		} else {
			uni = "unidade";
		}
		if (dezena == 0 && centena > 0 && unidade > 0) {
			System.out.println(numero + " = " + centena + " "+ centen + " e " + unidade + " " + uni);
		} else if (dezena == 0 && centena == 0 && unidade > 0) {
			System.out.println(numero + " = " + unidade + " " + uni);
		} else if (dezena == 0 && centena > 0 && unidade == 0) {
			System.out.println(numero + " = " + centena +" " + centen);
		} else if (dezena > 0 && centena == 0 && unidade == 0) {
			System.out.println(numero +" = " + dezena + " " + dezen);
		} else if (dezena > 0 && centena == 0 && unidade > 0) {
			System.out.println(numero +" = " + dezena + " "+ dezen + " e " + unidade + " " + uni);
		} else if (dezena > 0 && centena > 0 && unidade == 0) {
			System.out.println(numero +" = " + centena + " " + centen + " e " + dezena + " "+ dezen );
		} else if (dezena == 0 && centena == 0 && unidade == 0) {
			System.out.println("numero não possui unidade, centenas e dezenas ");
		}
		  else if (dezena > 0 && centena > 0 && unidade > 0 ) {
			System.out.println(numero + " = " + centena + " " + centen + ", " + dezena + " " + dezen + " e " + unidade + " " + uni);
		}
		sc.close();
	}

}
