/*Exercício 4 — Livro mais caro e mais barato
* Objetivo: encontrar o maior e o menor valor em um vetor de objetos.
* Requisitos: com o vetor do exercício 3, encontre o livro mais caro e o mais barato, guardando o
* objeto Livro (e não apenas o preço).
*
* Saída esperada:
* Mais caro: Java: Como Programar (R$ 289,00)
* Mais barato: O Cortiço (R$ 29,90)
*/
package Lista_Exercicios_Classes.LivroCaroBarato_04;

public class Main {
    public static void main(String[] args) {
        byte qtd = 5;
        Livros[] livro = new Livros[qtd ];

        livro[0] = new Livros("Java para leigos", 99.90f);
        livro[1] = new Livros("Javeiro Intermediário", 149.90f);
        livro[2] = new Livros("Mundo Avançado do Java", 219.50f);
        livro[3] = new Livros("Java + Banco", 55.99f);
        livro[4] = new Livros("Java 25 LTS - Aprendo novos conceitos", 349.90f);

        byte maiorPreco = 0;
        byte menorPreco = 0;
        for (byte i = 0; i < livro.length; i++) {
            if(livro[0].getPreco() < livro[i].getPreco()) maiorPreco = i; //Checa e armazena apenas o index
            if(livro[0].getPreco() > livro[i].getPreco()) menorPreco = i;
        }
        System.out.printf("Mais caro--: %s (R$ %.2f)", livro[maiorPreco].getNome(), livro[maiorPreco].getPreco()); //Recupera usando o index.
        System.out.printf("\nMais barato: %s (R$ %.2f)", livro[menorPreco].getNome(), livro[menorPreco].getPreco());
    }
}
