/* 20. Busca e troca na matriz
* Use a matriz { {10, 20}, {30, 40}, {50, 60}, {70, 80} }. Crie static boolean existe(int[]
* [] m, int numero) e static void substituir(int[][] m, int antigo, int novo), que troca só
* a primeira ocorrência. Leia um número: se existir, leia o novo valor, substitua e mostre a matriz. 
*
* Entrada:
* Buscar: 40
* Novo valor: 45
* Saída:
* 10 20
* 30 45
* 50 60
* 70 80
* OU
* Buscar: 25
* Não existe na matriz.
*/
package Lista_Exercicios_Vetores_Matrizes_Metodos;

import java.util.Scanner;

public class BuscaTrocaMatriz_20 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int[][] matriz = {{10, 20}, {30, 45}, {50, 60}, {70, 80}};
        
        System.out.print("\nBusque o Nº: ");
        int numero = scan.nextInt();

        if(existe(matriz, numero)){
            System.out.print("Novo valor: ");
            int novo = scan.nextInt();
            substituir(matriz, numero, novo);
        }else{
            System.out.println("Não existe na matriz.");
        }
        scan.close();
    }

    public static boolean existe(int[][] m, int numero){
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[0].length; j++) {
                if(numero == m[i][j]){
                    return true;
                }
            }
        }
        
        return false;
    }

    public static void substituir(int[][] m, int antigo, int novo){
        for (int i = 0; i < m.length; i++) {
            for (int j = 0; j < m[0].length; j++) {
                if(antigo == m[i][j]){
                    m[i][j] = novo;
                }
            }
        }

        for (int i = 0; i < m.length; i++) {
            for(int j = 0; j < m[0].length; j++) {
                System.out.print(m[i][j] + " ");
            }
            System.out.println();
        }
    }
}
