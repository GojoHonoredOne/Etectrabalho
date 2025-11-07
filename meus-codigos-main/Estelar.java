package estelar;
import java.util.Scanner;

public class Estelar {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Digite o valor de n: ");
		int n = sc.nextInt();
		
		// Laço para cada linha
		for (int i = 1; i <= n; i++) {
			// Para cada linha imprime i estrelas separadas por espaço
			for (int j = 1; j <= i; j++) {
				System.out.print("* ");
			}
			System.out.println(); // pula para a próxima linha
		}
		
		sc.close();
	}
}
