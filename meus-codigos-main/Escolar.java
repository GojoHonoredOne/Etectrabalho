package escolar;
import java.util.Scanner;

public class Escolar {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int qtdTurmas; // quantidade de turmas
		int qtdAlunos; // quantidade de alunos em cada turma
		double somaMedias, mediaAluno, mediaTurma;
		
		// Leitura da quantidade de turmas
		System.out.print("Digite a quantidade de turmas: ");
		qtdTurmas = sc.nextInt();
		
		// Laço para cada turma
		for (int t = 1; t <= qtdTurmas; t++) {
			System.out.println("\n--- Turma " + t + " ---");
			
			System.out.print("Digite a quantidade de alunos da turma " + t + ": ");
			qtdAlunos = sc.nextInt();
			
			somaMedias = 0; // zera o acumulador para cada turma
			
			// Laço para cada aluno
			for (int a = 1; a <= qtdAlunos; a++) {
				System.out.print("Digite a média do aluno " + a + ": ");
				mediaAluno = sc.nextDouble();
				somaMedias += mediaAluno;
			}
			
			// Cálculo da média da turma
			mediaTurma = somaMedias / qtdAlunos;
			
			// Exibe o resultado
			System.out.printf("Média da turma %d: %.2f%n", t, mediaTurma);
		}
		
		sc.close();
	}
}
