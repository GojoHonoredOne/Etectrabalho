package contar;
import java.util.Scanner;

public class Contar {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		double num1, num2, resultado;
		int opcao;
		
		// Leitura dos números
		System.out.print("Digite o primeiro número: ");
		num1 = sc.nextDouble();
		
		System.out.print("Digite o segundo número: ");
		num2 = sc.nextDouble();
		
		// Exibição do menu
		System.out.println("\nEscolha uma opção:");
		System.out.println("1 - Somar os números");
		System.out.println("2 - Subtrair os números");
		System.out.println("3 - Multiplicar os números");
		System.out.println("4 - Dividir os números");
		System.out.print("Opção: ");
		opcao = sc.nextInt();
		
		// Estrutura de decisão
		switch (opcao) {
			case 1:
				resultado = num1 + num2;
				System.out.println("Resultado da soma: " + resultado);
				break;
				
			case 2:
				resultado = num1 - num2;
				System.out.println("Resultado da subtração: " + resultado);
				break;
				
			case 3:
				resultado = num1 * num2;
				System.out.println("Resultado da multiplicação: " + resultado);
				break;
				
			case 4:
				if (num2 != 0) {
					resultado = num1 / num2;
					System.out.println("Resultado da divisão: " + resultado);
				} else {
					System.out.println("Erro: divisão por zero não é permitida!");
				}
				break;
				
			default:
				System.out.println("Opção inválida!");
				break;
		}
		
		sc.close();
	}
}
