package aula01ApresRevis;

import java.util.Scanner;

public class Ativ03 {
	public static void main(String[] args) {
//		Importando o Scanner
		Scanner ler = new Scanner(System.in);

//		Entrada
		System.out.println("Informe o dia da semana: ");
		int dia = ler.nextInt();

//		Processamento e saída
		switch (dia) {
		case 1:
			System.out.println("Domingo");
			break;
		case 2:
			System.out.println("Segunda-feira");
			break;
		case 3:
			System.out.println("Terça-feira");
			break;
		case 4:
			System.out.println("Quarta-feira");
			break;
		case 5:
			System.out.println("Quinta-feira");
			break;
		case 6:
			System.out.println("Sexta-feira");
			break;
		case 7:
			System.out.println("Sábado");
			break;
		default:
			System.out.println("Inválido");
		}
//		Fechando Scanner
		ler.close();
	}

}