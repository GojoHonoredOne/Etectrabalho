package people;
import java.util.Scanner;

public class People {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		// Declaração das variáveis
		String nome, endereco, telefone;
		
		// Entrada de dados
		System.out.print("Digite seu nome: ");
		nome = sc.nextLine();
		
		System.out.print("Digite seu endereço: ");
		endereco = sc.nextLine();
		
		System.out.print("Digite seu telefone: ");
		telefone = sc.nextLine();
		
		// Exibição dos dados em uma única linha
		System.out.println("\nDados digitados:");
		System.out.println(nome + " - " + endereco + " - " + telefone);
		
		sc.close();
	}
}
