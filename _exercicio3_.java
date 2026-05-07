package lista10array_;

import java.util.Random;

public class _exercicio3_ {
    public static void main(String[] args) {
        int vect[] = new int[20];
        int par [] = new int[20];
        int cont = 0;
        Random rand = new Random();
        for (int num = 0; num < 20; num++) {
            vect[num] = rand.nextInt(100);
            System.out.println("Vect[" + num + "] = " + vect[num]);
            if (vect[num] % 2 == 0) {
                par[cont] = vect[num];
                cont++;
            }
        }

        System.out.println("Números pares:");

        for (int i = 0; i < cont; i++) {
            System.out.println(par[i]);
        }
    }
}