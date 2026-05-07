package lista10array_;

import java.util.Scanner;

public class _exercicio7_ {
    public static void main(String[] args) {
        char[] gabarito = {'A', 'B', 'C', 'D', 'E', 'A', 'B', 'C', 'D', 'E'};
        char[] respostas = new char[10];
        Scanner leitor = new Scanner(System.in);
        int acertos = 0;

        for (int i = 0; i < 10; i++) {
            System.out.print("Resposta da questão " + (i + 1) + ": ");
            respostas[i] = leitor.next().toUpperCase().charAt(0);

            if (respostas[i] == gabarito[i]) {
                acertos++;
            }
        }

        System.out.println("Total de acertos: " + acertos);
    }
}