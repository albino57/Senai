/*22. Estoque da papelaria
* Use três vetores paralelos já preenchidos:
* Produto | Quantidade | Preço
* Caderno | 10         | 18,90
* Caneta  | 25         | 2,50
* Lápis   | 30         | 1,20
* Borracha|  8         | 3,00
*
* Faça um menu que repete até a opção 0: 1 listar estoque, 2 entrada de produto, 3 venda (não
* vende se faltar estoque), 4 valor total do estoque.
*
=== PAPELARIA ===
1 - Listar estoque
2 - Entrada de produto
3 - Saída (venda)
4 - Valor total do estoque
0 - Sair

Opção: 3
Código do produto (1 a 4): 2
Quantidade vendida: 5
Venda: R$ 12,50. Restam 20.

Opção: 3
Código do produto (1 a 4): 4
Quantidade vendida: 12
Estoque insuficiente. Disponível: 8

Opção: 4
Valor total: R$ 299,00
*/
package Lista_Exercicios_Vetores_Matrizes_Metodos;

import java.util.Scanner;

public class EstoquePapelaria_22 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String[] produto = { "Caderno", "Caneta", "Lápis", "Borracha" };
        int[] qtd = { 10, 25, 30, 8 };
        double[] valor = { 18.90, 2.50, 1.20, 3.00 };

        menu();
        int opcao = scan.nextInt();
        while (opcao != 0) {
            switch (opcao) {
                case 1:
                    listarEstoque(produto, qtd, valor);
                    break;
                case 2:
                    entradaProduto(produto, qtd, scan);
                    break;
                case 3:
                    saídaProduto(produto, qtd, valor, scan);
                    break;
                case 4:
                    valorTotalEstoque(produto, qtd, valor);
                    break;
                case 0:
                    scan.close();
                    break;
                default:
                    System.out.printf("Opção %d não é inválida!", opcao);
            }
            menu();
            opcao = scan.nextInt();
        }
        scan.close();
    }

    public static void valorTotalEstoque(String[] produto, int[] qtd, double[] valor){
        System.out.print("-----------------------------");
        System.out.println("\n- E s t o q u e   T o t a l -\n");
        double valorTotalEstoque = 0;
        for (int i = 0; i < produto.length; i++) {
            valorTotalEstoque += qtd[i] * valor[i];
        }
        System.out.printf("Valor total do estoque: %.2f", valorTotalEstoque);
        pausa();
    }

    public static void saídaProduto(String[] produto, int[] qtd, double[] valor, Scanner scan) {
        System.out.print("-----------------------------------");
        System.out.println("\n- S a i d a   d e   P r o d u t o -\n");

        int produtoNum = escolhaProduto(produto, scan);

        System.out.printf("Quantidade vendida(%d em estoque): ", qtd[produtoNum]);
        int produtoQuantidade = scan.nextInt();
        while (produtoQuantidade <= 0 || produtoQuantidade > qtd[produtoNum]) {
            System.out.printf("\nDigite uma quantidade vendida válida(%d em estoque): ", qtd[produtoNum]);
            produtoQuantidade = scan.nextInt();
        }
        qtd[produtoNum] -= produtoQuantidade;

        System.out.printf("Venda: %.2f. Restam: %d", (produtoQuantidade * valor[produtoNum]), qtd[produtoNum]);
        pausa();
    }

    public static void entradaProduto(String[] produto, int[] qtd, Scanner scan) {
        System.out.print("----------------------------------------");
        System.out.println("\n- E n t r a  d a   d e   P r o d u t o -\n");

        int produtoNum = escolhaProduto(produto, scan);

        System.out.print("\nDigite a nova quantidade desejada: ");
        int produtoQuantidade = scan.nextInt();
        while (produtoQuantidade < 0) {
            System.out.print("\nDigite uma quantidade válida: ");
            produtoQuantidade = scan.nextInt();
        }

        qtd[produtoNum] = produtoQuantidade;

        System.out.printf("-Quantidade atual: %d", qtd[produtoNum]);
        pausa();
    }

    public static void listarEstoque(String[] produto, int[] qtd, double[] valor) {
        System.out.print("-------------------------------------");
        System.out.println("\n- L i s t a   d e   p r o d u t o s -");
        System.out.print("\nProduto | Quantidade | Preço");
        for (int i = 0; i < valor.length; i++) {
            System.out.printf("\n%s | %d | %.2f", produto[i], qtd[i], valor[i]);
        }

        System.out.print("\nEnter para continuar...");
        try {
            System.in.read();
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println();
    }

    public static void menu() {
        System.out.print("------------------------------------------");
        System.out.println("\n--- E s t o q u e    P a p e l a r i a ---");
        System.out.print("\n1 - Listar estoque");
        System.out.print("\n2 - Entrada de produto");
        System.out.print("\n3 - Saída (venda)");
        System.out.print("\n4 - Valor total do estoque.");
        System.out.print("\n0 - Sair");
        System.out.print("\nDigite a opção desejada: ");
    }

    public static int escolhaProduto(String[] produto, Scanner scan) {
        for (int i = 0; i < produto.length; i++) {
            System.out.printf("%d-%s ", i + 1, produto[i]);
        }
        System.out.print("\nEscolha o produto: ");
        int produtoNum = scan.nextInt();
        while (produtoNum < 1 || produtoNum > produto.length) {
            System.out.printf("\nEscolha um produto válido de 1 a %d: ", produto.length);
            produtoNum = scan.nextInt();
        }
        return produtoNum - 1;
    }

    public static void pausa(){
        System.out.print("\nEnter para continuar...");

        try {
            System.in.read();
        } catch (Exception e) {
            e.printStackTrace();
        }

        System.out.println();
    }
}
