package lista10array_;

import java.util.Scanner;

public class _exercicio4_ {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String [] vect = new String[10];
        for (int num = 0; num < 10; num++) {
            System.out.println("Digite o nome dos alunos: ");
            vect[num] = sc.next();
        }
        System.out.println("Ordem inversa: ");
        for (int num = 9; num>= 0; num--) {
            System.out.println(vect[num]);
        }
        sc.close();
    }
}
