/*Exercício 19 — Retirada de estoque com busca 
* Objetivo: usar o resultado da busca para alterar o objeto encontrado.
* Requisitos: crie um vetor com os quatro produtos de teste. Leia o nome de um produto com
* nextLine() e, na linha seguinte, a quantidade a remover. Busque o produto pelo nome com equals().
* Se ele existir, chame removerEstoque() e exiba o produto com exibir(); caso contrário, exiba "Produto não encontrado.".
* Testes (uma execução para cada linha):
*
* Entrada (uma por linha) | Saída esperada
* Caderno, 5              | Caderno | R$ 18,90 | 2 un.
* Régua, 3                | Produto não encontrado.
* Caderno, 10             | Estoque insuficiente. e, em seguida, Caderno | R$ 18,90 | 7 un.
*/
package Lista_Exercicios_Classes.RetiradaEstoqueBusca_19;

import java.util.Scanner;

public class Main {
   public static void main(String[] args) {
      byte qtd = 2;
      Scanner scan = new Scanner(System.in);
      Produto[] produtos = new Produto[qtd];

      produtos[0] = new Produto("Caderno", 18.90, 7);
      produtos[1] = new Produto("Lápis", 1.90, 9);

      System.out.print("Digite o nome do produto: ");
      String nomeProduto = scan.next();
      System.out.print("Digite a quantida a remover do estoque: ");
      short qtdRemover = scan.nextShort();
      scan.close();
      
      renderizarProduto(produtos, nomeProduto, qtdRemover);
   
   } 

   public static void renderizarProduto(Produto[] produtos, String nomeProduto, short qtdRemover){
      byte decisao = Produto.encontrarProduto(produtos, nomeProduto, qtdRemover);
      byte index = Produto.encontrarProduto(produtos, nomeProduto);
      if(decisao == -2){
         System.out.printf("%s, %d  > Estoque insuficiente,  %s | %.2f | %d un.", nomeProduto, qtdRemover, produtos[index].getNome(), produtos[index].getPreco(), produtos[index].getEstoque());   
      }else if (decisao > -1) {
         System.out.printf("%s, %d  >  %s | %.2f | %d un.", nomeProduto, qtdRemover, produtos[index].getNome(), produtos[index].getPreco(), produtos[index].getEstoque());
      }else{
         System.out.printf("%s, %d  >  Produto não encontrado.", nomeProduto, qtdRemover);
      }
   }
}
