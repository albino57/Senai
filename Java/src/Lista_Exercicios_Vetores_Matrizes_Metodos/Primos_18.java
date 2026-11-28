/* 18. Primos
Leia 8 inteiros. Crie static boolean ehPrimo(int n) e static int[] filtrarPrimos(int[] v),
que devolve um novo vetor só com os primos.
* Entrada: 2 9 11 15 17 1 23 24
* Saída: 
* Primos encontrados: 2 11 17 23
* Total: 4 de 8
*/
package Lista_Exercicios_Vetores_Matrizes_Metodos;

import java.util.Scanner;

public class Primos_18 {
    public static void main(String[] args) {
        //int[] vetorPrimos = {2, 9, 11, 15, 17, 1, 23, 24};
        Scanner scan = new Scanner(System.in);
        int[] vetorPrimos = new int[8];
        int[] totalPrimos = new int[8];
        int contPrimos = 0;

        for (int i = 0; i < totalPrimos.length; i++) {
            System.out.printf("Digite o %dº de %d número: ", i+1, vetorPrimos.length);
            vetorPrimos[i] = scan.nextInt();
        }
        scan.close();

        totalPrimos = filtrarPrimos(vetorPrimos);
        System.out.print("---------------------------------\n4");

        System.out.print("Primos encontrados:");
        for (int i = 0; i < totalPrimos.length; i++) {
            if(totalPrimos[i] > 0){
                System.out.printf(" %d", totalPrimos[i]);
            }
        }

        System.out.print("\nTotal: ");
        for (int i = 0; i < vetorPrimos.length; i++) {
            if(totalPrimos[i] > 0){
                contPrimos++;
            }
        }
        System.out.printf("%d de %d", contPrimos, vetorPrimos.length);
    }

    static boolean ehPrimo(int numPrimo){
        boolean primo = true;
        if (numPrimo <= 1) return false;
        if (numPrimo == 2) return true;

        for (int i = 2; i <= Math.sqrt(numPrimo); i++) {
            if (numPrimo % i == 0) return false;
        }
        return primo;
    }

    static int[] filtrarPrimos(int[] numPrimos){
        int[] totalPrimos = new int[8];

        for (int i = 0; i < numPrimos.length; i++) {
            if (ehPrimo(numPrimos[i])){
                totalPrimos[i] = numPrimos[i];
            }
        }
        return totalPrimos;
    }
}
