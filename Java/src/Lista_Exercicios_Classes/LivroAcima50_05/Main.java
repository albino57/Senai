/*Exercício 5 — Livros acima de R$ 50,00
* Objetivo: contar os elementos que atendem a uma condição.
* Requisitos: com o vetor do exercício 3, conte quantos livros custam mais de R$ 50,00.
*
* Saída esperada:
* Livros acima de R$ 50,00: 2
*/
package Lista_Exercicios_Classes.LivroAcima50_05;

public class Main {
    public static void main(String[] args) {
        byte qtd = 5;
        Livros[] livro = new Livros[qtd ];

        livro[0] = new Livros("Java para leigos", 99.90f);
        livro[1] = new Livros("Javeiro Intermediário", 149.90f);
        livro[2] = new Livros("Mundo Avançado do Java", 219.50f);
        livro[3] = new Livros("Java + Banco", 49.99f);
        livro[4] = new Livros("Java 25 LTS - Aprendo novos conceitos", 349.90f);

        byte qtdLivros = 0;
        for (byte i = 0; i < livro.length; i++) {
            if(livro[i].getPreco() > 50.0) qtdLivros++;
        }
        System.out.printf("Livros acima de R$ 50,00: %d", qtdLivros);
    }
}
