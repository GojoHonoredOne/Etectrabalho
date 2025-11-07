package animals;
import java.util.Scanner;

public class Animals {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Digite a quantidade de animais na loja: ");
		int quantidade = sc.nextInt();
		
		int countGatos = 0;
		int countCachorros = 0;
		
		for (int i = 1; i <= quantidade; i++) {
			System.out.print("Digite o tipo do animal " + i + " (gato/cachorro): ");
			String tipo = sc.next().toLowerCase();
			
			// Verifica o tipo e incrementa os contadores
			if (tipo.equals("gato")) {
				countGatos++;
			} else if (tipo.equals("cachorro")) {
				countCachorros++;
			} else {
				System.out.println("Tipo inválido! Digite 'gato' ou 'cachorro'.");
				i--; // repete a leitura para o mesmo animal
			}
		}
		
		// Exibe a quantidade de cada tipo
		System.out.println("\nQuantidade de gatos: " + countGatos);
		System.out.println("Quantidade de cachorros: " + countCachorros);
		
		sc.close();
	}
}
