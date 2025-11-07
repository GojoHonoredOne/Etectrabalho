package vavel;
import java.util.Scanner;

public class Variavel {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int x, y, temp;
		
		// Leitura das variáveis
		System.out.print("Digite o valor de x: ");
		x = sc.nextInt();
		
		System.out.print("Digite o valor de y: ");
		y = sc.nextInt();
		
		// Exibe os valores antes da troca
		System.out.println("\nAntes da troca:");
		System.out.println("x = " + x);
		System.out.println("y = " + y);
		
		// Troca dos valores
		temp = x;
		x = y;
		y = temp;
		
		// Exibe os valores depois da troca
		System.out.println("\nDepois da troca:");
		System.out.println("x = " + x);
		System.out.println("y = " + y);
		
		sc.close();
	}
}
