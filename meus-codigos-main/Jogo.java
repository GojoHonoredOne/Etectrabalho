package jogo;
import java.util.Scanner;

public class Jogo {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		String respostaCorreta = "conhecimento"; // resposta da charada
		String respostaUsuario = "";
		
		System.out.println("Jogo de Adivinhação!");
		System.out.println("Pergunta: O que é, o que é? Quanto mais se tira, mais a gente tem?");
		
		// Laço até o usuário acertar
		while (true) {
			System.out.print("Digite sua resposta: ");
			respostaUsuario = sc.nextLine().trim().toLowerCase();
			
			if (respostaUsuario.equals(respostaCorreta)) {
				System.out.println("Parabéns! Você acertou!");
				break;
			} else {
				System.out.println("Resposta incorreta. Tente novamente!");
			}
		}
		
		sc.close();
	}
}
