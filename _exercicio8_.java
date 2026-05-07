package lista10array_;

import java.util.Scanner;

public class _exercicio8_ {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        int[] vetor = new int[12];

        for (int i = 0; i < 12; i++) {
            System.out.print("Posição " + i + ": ");
            vetor[i] = leitor.nextInt();
        }

        for (int i = 0; i < 6; i++) {
            int temp = vetor[i];
            vetor[i] = vetor[i + 6];
            vetor[i + 6] = temp;
        }

        System.out.print("Vetor Resultante: ");
        for (int num : vetor) System.out.print(num + " ");
    }
}