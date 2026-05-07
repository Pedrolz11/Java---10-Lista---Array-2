package lista10array_;

import java.util.Scanner;

public class _exercicio1_ {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite 10 números: ");
        int vect[] = new int[10];
        int soma = 0;
        for (int num = 0; num < vect.length; num++) {
            vect[num] = sc.nextInt();
            soma += vect[num];
        }
        System.out.println("Soma total: " +soma);
        System.out.println("Média: " +soma/10);
    }
}
