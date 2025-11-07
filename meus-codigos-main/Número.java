package numero;

import java.util.Scanner;

public class Número {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in); // Cria um objeto Scanner para leitura

        System.out.print("Digite um número inteiro: ");
        int numero = scanner.nextInt(); // Lê o número inteiro

        int antecessor = numero - 1; // Calcula o antecessor

        System.out.println("O antecessor de " + numero + " é " + antecessor); // Mostra o resultado

        scanner.close(); // Fecha o Scanner
    }

}
