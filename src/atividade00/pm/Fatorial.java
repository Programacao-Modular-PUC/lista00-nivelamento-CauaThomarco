package atividade00.pm;

import java.util.Scanner;

public class Fatorial {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        System.out.print("Digite um número: ");
        int x = leitor.nextInt();

        long fatorial = 1;
        for (int i = 1; i <= x; i++) {
            fatorial *= i;
        }

        System.out.println(x + "! = " + fatorial);
    }
}