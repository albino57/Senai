/*Exercício 3 — Total e preço médio dos livros
* Objetivo: acumular valores de um vetor de objetos.
* Requisitos: crie a classe Livro e um vetor com os cinco livros de teste. Calcule e exiba o total dos
* preços e o preço médio, com duas casas decimais.
*
* Saída esperada:
* Total: R$ 487,20
* Preço médio: R$ 97,44
 */
package Lista_Exercicios_Classes.TotalPrecoMedioLivros03;

public class Main {
    public static void main(String[] args) {
        byte qtd = 5;
        Livros[] livro = new Livros[qtd];

        livro[0] = new Livros("Java para leigos", 99.90f);
        livro[1] = new Livros("Javeiro Intermediário", 149.90f);
        livro[2] = new Livros("Mundo Avançado do Java", 219.50f);
        livro[3] = new Livros("Java + Banco", 55.99f);
        livro[4] = new Livros("Java 25 LTS - Aprendo novos conceitos", 349.90f);

        float soma = 0f;
        for (int i = 0; i < livro.length; i++) {
            soma += livro[i].getPreco(); 
        }

        System.out.printf("Total------: R$ %.2f\n", soma);
        System.out.printf("Preço média: R$ %.2f", soma / livro.length);
    }
}
