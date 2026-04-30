// Exercicio 3: Thiago Barbosa De Oliveira

import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int soma = 0;
        int numerosPares = 0;
        Random random = new Random();
        for (int i = 0; i < 10; i++) {
            int numero = random.nextInt(20) + 1;
            System.out.println((i + 1) + ". Número aleatório: " + numero);
            soma += numero;
            if (numero % 2 == 0)  {
                numerosPares++;
            }
        }

        double media = (double) soma / 10;

        System.out.println("\n--- RESULTADO ---");
        System.out.println("Soma total: " + soma);
        System.out.println("Média: " + media);
        System.out.println("Números pares: " + numerosPares);
    }
}