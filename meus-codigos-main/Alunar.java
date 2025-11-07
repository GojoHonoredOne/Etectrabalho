package alunar;
import java.util.Scanner;

public class Alunar {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Digite a quantidade de alunos na turma: ");
		int quantidadeAlunos = sc.nextInt();
		
		for (int i = 1; i <= quantidadeAlunos; i++) {
			System.out.println("\nAluno " + i + ":");
			
			System.out.print("Digite a primeira nota: ");
			double nota1 = sc.nextDouble();
			
			System.out.print("Digite a segunda nota: ");
			double nota2 = sc.nextDouble();
			
			double media = (nota1 + nota2) / 2.0;
			
			System.out.printf("Média: %.2f - ", media);
			
			if (media >= 6.0) {
				System.out.println("Aprovado");
			} else {
				System.out.println("Reprovado");
			}
		}
		
		sc.close();
	}
}
