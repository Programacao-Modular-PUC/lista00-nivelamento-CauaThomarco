package atividade00.pm;

import java.util.Scanner;

public class Vetor {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);

        int[] v = new int[3];
        System.out.print("Digite x: "); v[0] = leitor.nextInt();
        System.out.print("Digite y: "); v[1] = leitor.nextInt();
        System.out.print("Digite z: "); v[2] = leitor.nextInt();

        int x = v[0], y = v[1], z = v[2];

        int maior = v[0];
        for (int n : v) if (n > maior) maior = n;
        System.out.println("Maior: " + maior);

        int menor = v[0];
        for (int n : v) if (n < menor) menor = n;
        System.out.println("Menor: " + menor);

        if (x >= y && x <= z)
            System.out.println(x + " está dentro do intervalo [" + y + ", " + z + "]");
        else
            System.out.println(x + " está fora do intervalo [" + y + ", " + z + "]");

        if (x % y == 0 && x % z == 0)
            System.out.println(x + " é divisível por " + y + " e por " + z);
        else
            System.out.println(x + " não é divisível por " + y + " e por " + z);
    }
}