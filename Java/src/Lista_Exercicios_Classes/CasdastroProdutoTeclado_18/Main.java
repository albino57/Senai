/*Exercício 18 — Cadastro de produtos pelo teclado
* Objetivo: criar um vetor com tamanho informado pelo usuário e preenchê-lo com Scanner.
* Requisitos: leia a quantidade de produtos e crie o vetor com esse tamanho (new Produto[quantidade]). 
* Para cada produto, leia o nome, o preço e a quantidade, um valor por linha, e
* crie o objeto Produto no vetor. Exiba o valor total do estoque e o produto com o maior valor em
* estoque (use calcularValorTotal(), que devolve preço × quantidade).
*
* Dica: depois de nextInt() ou nextDouble(), chame sc.nextLine() antes de ler o nome com nextLine(),
* como no exemplo LeituraDados da Aula 06.
*
* Teste (digite um valor por linha): 3, Caneta, 2,50, 40, Caderno, 18,90, 7, Borracha, 1,20, 15.
* Saída esperada (após as entradas):
* Valor total do estoque: R$ 250,30
* Maior valor em estoque: Caderno (R$ 132,30)
*/
package Lista_Exercicios_Classes.CasdastroProdutoTeclado_18;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        int qtdProdutos;
        System.out.print("Digite a quantidade de produtos (ex: 5): ");
        qtdProdutos = scan.nextInt();
        while (qtdProdutos <= 0) {
            System.out.print("Quantidade inválida, digite a quantidade de produtos CORRETAMENTE (ex: >= 1 ): ");
            qtdProdutos = scan.nextInt();
        }
        System.out.print("--------------------------------------------\n");

        String[] nomeProduto = new String[qtdProdutos];
        double[] precoProduto = new double[qtdProdutos];
        int[] estoqueQtd = new int[qtdProdutos];

        entradaDados(scan, nomeProduto, precoProduto, estoqueQtd);
        scan.close();

        Produtos[] produto = new Produtos[qtdProdutos];
        for (int i = 0; i < produto.length; i++) {
            produto[i] = new Produtos(nomeProduto[i], precoProduto[i], estoqueQtd[i]);
        }

        System.out.printf("Valor total do estoque: R$ %.2f", Produtos.calcularValorTotal(produto));
        System.out.println();

        int index = Produtos.procurarMaiorValor(produto);
        double preco = produto[index].getPreco() * produto[index].getEstoque();
        System.out.printf("Maior valor em estoque: %s (R$ %.2f)", produto[index].getNome(), preco);

    }

    public static void entradaDados(Scanner scan, String[] nomeProduto, double[] precoProduto, int[] estoqueQtd) {
        for (int i = 0; i < estoqueQtd.length; i++) {
            //IF para estilização apenas.
            if (estoqueQtd.length == 1) {
                System.out.printf("Ditite o produto (Ex: Caderno): ", i + 1, estoqueQtd.length);
                nomeProduto[i] = scan.next();

                System.out.printf("Digite o preço da(o) %s (Ex: 12,50): ", i + 1, estoqueQtd.length,
                        nomeProduto[i]);
                precoProduto[i] = scan.nextDouble();

                System.out.printf("Digite o tamanho do estoque da(o) %s (Ex: 40): ", i + 1, estoqueQtd.length,
                        nomeProduto[i]);
                estoqueQtd[i] = scan.nextInt();

                System.out.print("--------------------------------------------------------------\n");
            } else {
                System.out.printf("Ditite o %dº/%d produto (Ex: Caderno): ", i + 1, estoqueQtd.length);
                nomeProduto[i] = scan.next();

                System.out.printf("Digite o %dº/%d preço da(o) %s (Ex: 12,50): ", i + 1, estoqueQtd.length,
                        nomeProduto[i]);
                precoProduto[i] = scan.nextDouble();

                System.out.printf("Digite o %dº/%d tamanho do estoque da(o) %s (Ex: 40): ", i + 1, estoqueQtd.length,
                        nomeProduto[i]);
                estoqueQtd[i] = scan.nextInt();

                System.out.print("--------------------------------------------------------------\n");
            }
        }
    }
}
