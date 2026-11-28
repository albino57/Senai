/* 19. Matriz simétrica
* Leia uma matriz 4×4 e diga se ela é simétrica (m[l][c] == m[c][l] em todas as posições). Crie
* static boolean ehSimetrica(int[][] m) e static void mostrar(int[][] m).
* Entrada:
* 1   2   3   4
* 2   5   6   7
* 3   6   8   9
* 4   7   9   0
* Saída:
* A matriz é simétrica.
*/
package Lista_Exercicios_Vetores_Matrizes_Metodos;

public class MatrizSimetrica_19 {
    public static void main(String[] args) {
        int[][] matriz = {{1, 2, 3, 4}, {2, 5, 6, 7}, {3, 6, 8, 9}, {4, 7, 9, 0}};

        mostrar(matriz);
        System.out.print(ehSimetrica(matriz) == true ? "\tA matriz é simétrica." : "\tA matriz não é simétrica.");
    }

    static boolean ehSimetrica(int[][] matriz){
        int linha = 0, coluna = 0;
        boolean simetrica = false;

        linha = matriz.length;
        coluna = matriz[0].length;

        simetrica = linha == coluna ? true : false;
        return simetrica;
    }

    static void mostrar(int[][] matriz){
        System.out.println("Matriz: ");

        for (int i = 0; i < matriz.length; i++) {
            System.out.print("\t"); //Apenas visual, não inffluência no código.
            for (int j = 0; j < matriz[0].length; j++) {
                System.out.print(matriz[i][j] + " ");
            }
            System.out.println();
        }
    }
}
