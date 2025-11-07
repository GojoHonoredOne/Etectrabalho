package maior;
import java.util.Scanner;

public class Maior {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int x, y;
		
		// Leitura dos valores
		System.out.print("Digite o valor de x: ");
		x = sc.nextInt();
		
		System.out.print("Digite o valor de y: ");
		y = sc.nextInt();
		
		// Verificação do maior valor
		if (x > y) {
			System.out.println("O maior valor é: " + x);
		} else if (y > x) {
			System.out.println("O maior valor é: " + y);
		} else {
			System.out.println("Os valores são iguais.");
		}
		
		sc.close();
	}
}
