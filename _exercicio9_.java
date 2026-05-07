package lista10array_;

import java.util.Scanner;

public class _exercicio9_ {
    public static void main(String[] args) {
        Scanner leitor = new Scanner(System.in);
        char[] letras = new char[15];
        int vogais = 0;
        String listaVogais = "AEIOUaeiou";

        for (int i = 0; i < 15; i++) {
            System.out.print("Digite o " + (i + 1) + "º caractere: ");
            letras[i] = leitor.next().charAt(0);

            if (listaVogais.indexOf(letras[i]) != -1) {
                vogais++;
            }
        }

        System.out.println("Total de vogais digitadas: " + vogais);
    }
}
