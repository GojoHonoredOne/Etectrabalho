package gen;
import java.util.Scanner;

public class Gen {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		char sexo;
		
		// Leitura da letra que representa o sexo
		System.out.print("Digite o sexo (M para Masculino, F para Feminino): ");
		sexo = sc.next().toUpperCase().charAt(0); // Lê a primeira letra e converte para maiúscula
		
		// Verificação do sexo e exibição da mensagem correspondente
		if (sexo == 'M') {
			System.out.println("Seja bem-vindo, Senhor!");
		} else if (sexo == 'F') {
			System.out.println("Seja bem-vinda, Senhora!");
		} else {
			System.out.println("Sexo inválido! Digite apenas M ou F.");
		}
		
		sc.close();
	}
}
