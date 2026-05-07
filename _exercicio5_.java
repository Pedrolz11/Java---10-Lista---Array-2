package lista10array_;

import java.util.Scanner;

public class _exercicio5_ {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] vect = {10, 11, 13, 17, 29, 35, 37, 42, 48, 50};
        {
            System.out.print("Digite um número para pesquisar: ");
            int busca = sc.nextInt();
            boolean encontrado = false;

            for (int i = 0; i < vect.length; i++) {
                if (vect[i] == busca) {
                    System.out.println("Número encontrado no índice: " + i);
                    encontrado = true;
                    break;
                }
            }
            if (!encontrado) System.out.println("O número não foi encontrado.");
        }
    }
}
