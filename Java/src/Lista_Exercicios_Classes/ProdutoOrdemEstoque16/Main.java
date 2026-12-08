/*Exercício 16 — Produtos em ordem de estoque
* Objetivo: ordenar um vetor de objetos em ordem decrescente por um atributo.
* Requisitos: crie um vetor com os quatro produtos de teste. Aplique o bubble sort comparando
* getQuantidade() e trocando os objetos Produto inteiros de posição, do maior para o menor estoque.
* Exiba os produtos com o método exibir() da classe Produto.
*
* Saída esperada:
* Produtos do maior para o menor estoque:
* Caneta | R$ 2,50 | 40 un.
* Lápis | R$ 1,50 | 30 un.
* Borracha | R$ 1,20 | 15 un.
* Caderno | R$ 18,90 | 7 un.
*/
package Lista_Exercicios_Classes.ProdutoOrdemEstoque16;

public class Main {
    public static void main(String[] args) {
        byte qtd = 5;
        Produtos[] produto = new Produtos[qtd];

        produto[0] = new Produtos("Borracha", 1.20, 15);
        produto[1] = new Produtos("Caneta", 2.50, 40);
        produto[2] = new Produtos("Caderno", 18.90, 7);
        produto[3] = new Produtos("Lápis", 1.50, 30);

        Produtos.ordenarVetor(produto);
        Produtos.renderizarVetor(produto);
    }
}
