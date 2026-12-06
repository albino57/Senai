/*Exercício 11 — Livros em ordem de preço
* Objetivo: ordenar um vetor de objetos por um atributo.
* Requisitos: com o vetor do exercício 3, aplique o bubble sort comparando os preços e trocando os
* objetos Livro de posição, como no exemplo MainOrdenarContas da Aula 09. Exiba os livros do mais barato ao mais caro.

* Saída esperada:
* O Cortiço | R$ 29,90
* Dom Casmurro | R$ 35,90
* Memórias Póstumas de Brás Cubas | R$ 42,50
* Lógica de Programação | R$ 89,90
* Java: Como Programar | R$ 289,00
*/
package Lista_Exercicios_Classes.LivrosOrdemPreco_11;

public class Main {
    public static void main(String[] args) {
        byte qtd = 6;
        Livros[] livro = new Livros[qtd];

        livro[0] = new Livros("Java para leigos", 99.90f);
        livro[1] = new Livros("Javeiro Intermediário", 149.90f);
        livro[2] = new Livros("Mundo Avançado do Java", 219.50f);
        livro[3] = new Livros("Java + Banco", 55.99f);
        livro[4] = new Livros("Java 25 LTS - Aprendo novos conceitos", 349.90f);

        Livros.ordernarVetorObjetvo(livro);

        System.out.print("--Livros ordenados--\n");
        Livros.renderizarVetor(livro);
    }
}
