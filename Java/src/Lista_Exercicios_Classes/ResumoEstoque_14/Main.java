/*Exercício 14 — Resumo do estoque
* Objetivo: calcular total, média e maior valor no mesmo percurso do vetor.
* Requisitos: crie um vetor com os quatro produtos de teste. Em um único laço, calcule o total de
* unidades em estoque e encontre o produto com a maior quantidade, guardando o objeto Produto.
* Depois do laço, calcule a média de unidades por produto. Exiba os três resultados.
*
* Saída esperada: 
* Total de unidades: 92
* Média por produto: 23.0
* Maior estoque: Caneta (40 un.)
*/
package Lista_Exercicios_Classes.ResumoEstoque_14;

public class Main {
    public static void main(String[] args) {
        byte qtd = 5;
        Produtos[] produto = new Produtos[qtd];
        
        produto[0] = new Produtos("Caneta",    19);
        produto[1] = new Produtos("Lápis",     25);
        produto[2] = new Produtos("Caderno",   30);
        produto[3] = new Produtos("Borracha",  27);
        produto[4] = new Produtos("Tesoura",   10);

        System.out.printf("Total de unidades: %d", Produtos.somarEstoque(produto));
        
        //Aqui converte o calculo de inteiros em double.
        double media = (double) Produtos.somarEstoque(produto) / produto.length;
        System.out.printf("\nMédia por produto: %.1f", media);

        int maiorEstoque = Produtos.maiorEstoque(produto);
        System.out.printf("\nMaior estoque: %s (%d un.)", produto[maiorEstoque].getNome(), produto[maiorEstoque].getEstoque());
    }
}
