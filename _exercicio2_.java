package lista10array_;

import java.util.Scanner;

public class _exercicio2_ {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Digite 15 números: ");

        int vect[] = new int[15];

        vect[0] = sc.nextInt();
       int maior = vect[0];
       int menor = vect[0];

        for (int num = 1; num < vect.length; num++) {
            vect[num] = sc.nextInt();
            System.out.println(num);
             if (vect[num] > maior) {
                 maior = vect[num];
            }
             if (vect[num] < menor){
                menor = vect[num];
            }
        }
        System.out.println("Maior número: " +maior);
        System.out.println("Menor número: " +menor);
        sc.close();
    }
}
