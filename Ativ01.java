package aula01ApresRevis;

import java.util.Scanner;

public class Ativ01 {
	public static void main(String[] args) {
//		Importando o Scanner
		Scanner ler = new Scanner(System.in);

//		Entrada de valores
		System.out.println("Informe três números.\nPrimeiro número: ");
		int num1 = ler.nextInt();

		System.out.println("Segundo número: ");
		int num2 = ler.nextInt();

		System.out.println("Segundo número: ");
		int num3 = ler.nextInt();

//		Processamento e saída
		if (num1 > num2 && num1 > num3) {
			System.out.println("Dentre os três números, o maior é: " + num1);
		} else if (num2 > num3) {
			System.out.println("Dentre os três números, o maior é: " + num2);

		} else {

			System.out.println("Dentre os três números, o maior é: " + num3);
		}
//		Fechando o Scanner
		ler.close();
	}

}