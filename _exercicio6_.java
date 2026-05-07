package lista10array_;

import java.util.Scanner;

public class _exercicio6_ {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] vectA = {1, 3, 6, 8, 10, 11, 13, 17, 29, 32};
        int[] vectB = new int[10];
        for (int num = 0; num < 10; num++) {
        }
        System.out.println("Digite um número x (multiplicador): ");
        int x = sc.nextInt();
        System.out.print("Resultado do vetorB: ");
        for (int num = 0; num < 10; num++) {
            vectB[num] = vectA[num] * x;
            System.out.println(vectB[num] + "");
        }
    }
}