package massar;
import java.util.Scanner;

public class Massar {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		while (true) {
			System.out.print("Digite o peso (kg) da pessoa (ou 0 para sair): ");
			double peso = sc.nextDouble();
			
			System.out.print("Digite a altura (m) da pessoa (ou 0 para sair): ");
			double altura = sc.nextDouble();
			
			// Verifica se peso ou altura é menor ou igual a zero para encerrar
			if (peso <= 0 || altura <= 0) {
				System.out.println("Encerrando o programa.");
				break;
			}
			
			double imc = peso / (altura * altura);
			System.out.printf("IMC calculado: %.2f%n", imc);
		}
		
		sc.close();
	}
}
