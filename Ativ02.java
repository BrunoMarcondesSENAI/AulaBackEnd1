package aula01ApresRevis;

import java.util.Scanner;

public class Ativ02 {
	public static void main(String[] args) {
//		Importando o Scanner
		Scanner ler = new Scanner(System.in);

//Entrada de dados
		System.out.println("Informe o turno que você estuda:\nM = Matutino\nV = Vespertino\nN = Noturno");
		String escolha = ler.next();
//Processamento de dados e sáida
		if (escolha.equalsIgnoreCase("M")) {
			System.out.println("Bom dia!");
		} else if (escolha.equalsIgnoreCase("V")) {
			System.out.println("Boa tarde!");
		} else if (escolha.equalsIgnoreCase("N")) {
			System.out.println("Boa noite!");
		} else {
			System.out.println("Valor inválido!");
		}
//		Fechando o Scanner
		ler.close();
	}

}