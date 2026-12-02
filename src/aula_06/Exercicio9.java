package aula_06;

import java.util.Scanner;
import java.util.Random;

public class Exercicio9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        int numeroSecreto = random.nextInt(100) + 1;
        int tentativas = 0;
        int palpite;

        do {
            System.out.print("Adivinhe o número de 1 a 100: ");
            palpite = sc.nextInt();

            tentativas++;

            if (palpite < numeroSecreto) {
                System.out.println("O número secreto é maior!");
            } else if (palpite > numeroSecreto) {
                System.out.println("O número secreto é menor!");
            }

        } while (palpite != numeroSecreto);

        System.out.println("Parabéns! Você acertou!");
        System.out.println("Número de tentativas: " + tentativas);

        sc.close();
    }
}