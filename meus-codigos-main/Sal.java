package solario;

import java.util.Scanner;

public class Sal {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Leitura do salário
        System.out.print("Digite o salário do funcionário: ");
        double salario = scanner.nextDouble();

        // Cálculo do reajuste de 7%
        double novoSalario = salario * 1.07;

        // Exibição do novo salário
        System.out.printf("O novo salário com reajuste de 7%% é: R$ %.2f\n", novoSalario);

        scanner.close();
    }
}
