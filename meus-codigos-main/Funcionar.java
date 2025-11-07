package funcionar;
import java.util.Scanner;

public class Funcionar {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Digite a quantidade de funcionários na empresa: ");
		int qtdFuncionarios = sc.nextInt();
		sc.nextLine(); // consumir o ENTER deixado pelo nextInt
		
		int direitoFerias = 0;
		int semDireitoFerias = 0;
		
		for (int i = 1; i <= qtdFuncionarios; i++) {
			System.out.println("\nFuncionário " + i + ":");
			
			System.out.print("Digite o nome: ");
			String nome = sc.nextLine();
			
			System.out.print("Digite o tempo de serviço (em meses): ");
			int tempoServico = sc.nextInt();
			sc.nextLine(); // consumir o ENTER
			
			if (tempoServico > 12) {
				System.out.println(nome + " tem direito a férias.");
				direitoFerias++;
			} else {
				System.out.println(nome + " não tem direito a férias.");
				semDireitoFerias++;
			}
		}
		
		System.out.println("\nResumo:");
		System.out.println("Funcionários com direito a férias: " + direitoFerias);
		System.out.println("Funcionários sem direito a férias: " + semDireitoFerias);
		
		sc.close();
	}
}
