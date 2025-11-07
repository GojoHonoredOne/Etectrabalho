package multis;

import java.util.Scanner;

public class Multi {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Criando Scanner para ler entrada do usuário

        // Leitura dos dois números
        System.out.print("Digite o primeiro número (X): ");
        int x = scanner.nextInt();

        System.out.print("Digite o segundo número (Y): ");
        int y = scanner.nextInt();

        // Multiplicação
        int resultado = x * y;

        // Exibição do resultado
        System.out.println("O resultado da multiplicação de " + x + " por " + y + " é: " + resultado);

        scanner.close(); // Fechando o scanner
    }

}
