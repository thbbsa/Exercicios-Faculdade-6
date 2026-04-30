// Exercicio 2: Thiago Barbosa De Oliveira

import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner leitura = new Scanner(System.in);

        Random random = new Random();
        int numeroAleatorio = random.nextInt(50) + 1;

        int tentativas = 1;

        System.out.print("Digite um numero: ");
        int numeroEscolhido = leitura.nextInt();

        while (numeroEscolhido != numeroAleatorio) {
            if (numeroEscolhido > numeroAleatorio) {
                System.out.println("Menor");
            } else if (numeroEscolhido < numeroAleatorio) {
                System.out.println("Maior");
            }

            tentativas++;
            System.out.print("Digite um numero: ");
            numeroEscolhido = leitura.nextInt();
        }

        System.out.println("Acertou! O número era " + numeroAleatorio);
        System.out.println("Tentativas: " + tentativas);
    }
}