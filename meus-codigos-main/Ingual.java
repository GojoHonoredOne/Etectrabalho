package ingual;
import java.util.Scanner;

public class Ingual {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int x, y;
		
		// Leitura dos valores
		System.out.print("Digite o valor de x: ");
		x = sc.nextInt();
		
		System.out.print("Digite o valor de y: ");
		y = sc.nextInt();
		
		// Verificação se são iguais
		if (x == y) {
			System.out.println("Os valores são iguais.");
		} else {
			System.out.println("Os valores são diferentes.");
		}
		
		sc.close();
	}
}
