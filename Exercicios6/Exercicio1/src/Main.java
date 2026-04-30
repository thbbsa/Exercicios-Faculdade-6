// Exercicio 1: Thiago Barbosa De Oliveira


import java.util.Random;

public class Main {
    public static void main(String[] args) {
        Random random = new Random();
        int numero = random.nextInt(100) + 1;

        System.out.println("Numeros Aleatórios: " + numero);
    }
}