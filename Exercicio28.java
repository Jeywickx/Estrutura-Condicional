package EstruturaCondicional;

import java.util.Scanner;

public class Exercicio28 {

	public static void main(String[] args) {
		
		double kgFileDuplo, carneSelecionada, kgAlcatra, kgPicanha, quantidadeCarne, descontoCartao, desconto, precoTotal;
		int cartaoTabajara, tipoCarne;
		String tipo, alcatra = "Alcatra", picanha = "Picanha", fileDuplo = "File duplo";
		Scanner sc = new Scanner(System.in);
		System.out.println("Qual o tipo de carne deseja comprar? \n1 - Alcatra \n2 - File duplo \n3 - Picanha");
		tipoCarne = sc.nextInt();
		if (tipoCarne == 1) {
			tipo = alcatra;
		} else if (tipoCarne == 2) {
			tipo = fileDuplo;
		} else if (tipoCarne == 3) {
			tipo = picanha;
		} else {
			System.out.println("Tipo de carne informado inválido");
			sc.close();
			return;
		}
		System.out.println("Informe a quantidade de carne que deseja comprar em kg");
		quantidadeCarne = sc.nextDouble();
		if (quantidadeCarne <= 0) {
			System.out.println("Impossivel realizar a compra");
			sc.close();
			return;
		} else if (quantidadeCarne <= 5.0) {
			kgFileDuplo = 4.90;
			kgAlcatra = 5.90;
			kgPicanha = 6.90;
		} else {
			kgFileDuplo = 5.80;
			kgAlcatra = 6.80;
			kgPicanha = 7.80;
		}
		System.out.println("O cliente possui cartão tabajara? \n1 - Sim \n2 - Não");
		cartaoTabajara = sc.nextInt();
		if (cartaoTabajara == 1) {
			descontoCartao = 0.05;
		} else if (cartaoTabajara == 2) {
			descontoCartao = 0;
		} else {
			System.out.println("Opção inválida");
			sc.close();
			return;
		}
		if (tipoCarne == 1) {
			carneSelecionada = kgAlcatra;
		} else if (tipoCarne == 2) {
			carneSelecionada = kgFileDuplo;
		} else {
			carneSelecionada = kgPicanha;
		}
		precoTotal = (carneSelecionada*quantidadeCarne);
		descontoCartao = (descontoCartao * precoTotal);
		System.out.println("tipo de carne: " + tipo);
		System.out.println("Quantidade: " + quantidadeCarne + " kg");
		System.out.println("Preço total: " + (precoTotal));
		if (descontoCartao > 0) {
			precoTotal = (precoTotal - descontoCartao);
		System.out.println("Tipo de pagamento: Cartão tabajara");
		} else {
			System.out.println("Tipo de pagamento: Sem cartão tabajara");
			precoTotal = (carneSelecionada*quantidadeCarne);
		}
		System.out.printf("Valor do desconto: %.2f\n ", descontoCartao);
		System.out.println("Valor a pagar: RS: " + precoTotal);
		
	}
}
