package divi;

import java.util.Scanner;

public class Div {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Leitura dos números
        System.out.print("Digite o número X: ");
        int x = scanner.nextInt();

        System.out.print("Digite o número Y: ");
        int y = scanner.nextInt();

        // Verificação para evitar divisão por zero
        if (y == 0) {
            System.out.println("Erro: divisão por zero não é permitida.");
        } else {
            int quociente = x / y;  // Resultado da divisão inteira
            int resto = x % y;      // Resto da divisão

            System.out.println("Resultado da divisão: " + quociente);
            System.out.println("Resto da divisão: " + resto);
        }

        scanner.close();
    }
}
