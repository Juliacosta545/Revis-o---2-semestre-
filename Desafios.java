package atividades1;

import java.util.Scanner;

public class Desafios {
	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		System.out.print("Digite a pontuação de XP (1 a 1000): ");
		int XP = scanner.nextInt();
		String categoria;
		//PROCESSAMENTO
		if (XP >= 1 && XP <= 100) {
		categoria = "Noob";
		} else if (XP >= 100 && XP <= 500) {
		categoria = "Aprendiz";
		} else if (XP >= 501 && XP <= 1000) {
		categoria = "Pro";
		} else if (XP >= 1001 && XP <= 1001) {
		categoria = "Lendário";
		} else {
		categoria = "Erro: Pontuação fora do intervalo válido!";
		}
		System.out.println("Classificação: " + categoria);
		scanner.close();
	
	}

}
