package aula01ApresRevis;

import java.util.Scanner;

public class Desafio {
	public static void main(String[] args) {
//		Importando o Scanner
		Scanner ler = new Scanner(System.in);

//		Entrada
		System.out.println("Informe o salário");
		double salario = ler.nextDouble();
		int percentual = 0;
//Processamento
		double reajuste = 0;
		if (salario <= 1000) {
			reajuste = salario * 0.2;
			percentual = 20;
		} else if (salario >= 1500 && salario <= 1800) {
			reajuste = salario * 0.15;
			percentual = 15;
		} else if (salario >= 2000 && salario <= 2500) {
			reajuste = salario * 0.1;
			percentual = 10;
		} else if (salario >= 2500) {
			reajuste = salario * 0.05;
			percentual = 5;
		}
//		Saída
		else {
			System.out.println("Seu salário não foi reajustado");
		}
		System.out.println("\n\nINFORMAÇÕES:\n\nSeu salário antes do reajuste: " + salario);
		System.out.println("O percentual do desconto aplicado foi de: " + percentual + "%");
		System.out.println("O valor do aumento foi de: R$" + reajuste);
		System.out.println("O seu salário agora é de: R$" + (salario + reajuste));

//		Fechando Scanner
		ler.close();
	}

}