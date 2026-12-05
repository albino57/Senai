/*Exercício 10 — Ordenação de números
* Objetivo: implementar o bubble sort em um vetor de int.
* Requisitos: ordene em ordem crescente o vetor {42, 7, 19, 3, 25} e exiba o vetor antes e depois da ordenação.
*
* Saída esperada:
* Antes: 42 7 19 3 25
* Depois: 3 7 19 25 42
*/
package Lista_Exercicios_Classes.OrdenacaoNumeros_10;

public class Main {
    public static void main(String[] args) {
        int[] vetor = {42, 7, 19, 3, 25};
        OrdenarInteiro ordernarNumeros = new OrdenarInteiro(vetor.length, vetor);

        System.out.print("Antes-:");
        for (int i = 0; i < vetor.length; i++) {
            System.out.printf(" %d", vetor[i]);
        }
        System.out.println();

        System.out.print("Depois:");
        ordernarNumeros.ordenar();
        int[] vetorOrdenado = ordernarNumeros.getNumeros(); //Novo vetor recebo o vetor interiro vindo da classe
        for (int i = 0; i < vetor.length; i++) {
            System.out.printf(" %d", vetorOrdenado[i]);
        }
    }
}
