/*21. Ordenação (Bubble Sort)
* Leia 8 inteiros e ordene em ordem crescente trocando vizinhos fora de ordem, sem usar
* Arrays.sort. Mostre o vetor após cada passada e pare quando uma passada não fizer nenhuma troca.
* Entrada: 5 1 4 2 8 0 3 7
* Saída:
* Antes:     5 1 4 2 8 0 3 7
* Passada 1: 1 4 2 5 0 3 7 8
* Passada 2: 1 2 4 0 3 5 7 8
* Passada 3: 1 2 0 3 4 5 7 8
* Passada 4: 1 0 2 3 4 5 7 8
* Passada 5: 0 1 2 3 4 5 7 8
* Passada 6: 0 1 2 3 4 5 7 8
* Ordenado:  0 1 2 3 4 5 7 8
*/
package Lista_Exercicios_Vetores_Matrizes_Metodos;

import java.util.Scanner;

public class OrdenacaoBubbleSort_21 {
    public static void main(String[] args) {
        //int[] vet = {5, 1, 4, 2, 8, 0, 3, 7};
        Scanner scan = new Scanner(System.in);
        int[] vet = new int[8];
        int transfer = 0, cont = 0, contVetor = 0;

        for (int i = 0; i < vet.length; i++) {
            System.out.printf("Digite o %dºN: ", i+1);
            vet[i] = scan.nextInt();
        }
        scan.close();

        System.out.print("Antes----: ");
        imprimirVetor(vet);
        System.out.println();

        while (contVetor < vet.length-1) {
            System.out.printf("\nPassada %d: ", cont+1);
            for(int j = 0; j < vet.length-1; j++) {
                if(vet[j] > vet[j+1]){
                    transfer = vet[j+1];
                    vet[j+1] = vet[j];
                    vet[j] = transfer;
                    contVetor = 0; // Reset da variável.
                }else{
                    contVetor++;
                }
            }
            imprimirVetor(vet);
            cont++;
        }
        System.out.println();
        System.out.print("\nOrdenado-: ");
        imprimirVetor(vet);

    }

    public static void imprimirVetor(int[] vet){
        for (int i = 0; i < vet.length; i++) {
            System.out.print(vet[i] + " ");
        }
    }
}
