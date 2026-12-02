package aula_06;

import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número inteiro positivo de 1 a 20: ");
        int numero = sc.nextInt();

        long fatorial = 1;
        int i = 1;

        if (numero >= 1 && numero <= 20) {
            do {
                fatorial *= i;
                i++;
            } while (i <= numero);

            System.out.println("Fatorial: " + fatorial);
        } else {
            System.out.println("Número inválido!");
        }

        sc.close();
    }
}