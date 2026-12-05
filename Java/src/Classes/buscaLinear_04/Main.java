package Classes.buscaLinear_04;

public class Main {
    public static void main(String[] args) {
        Produto[] listaProduto = new Produto[4];

        listaProduto[0] = new Produto("Caneta", 2.50, 40);
        listaProduto[1] = new Produto("Caderno", 18.90, 7);
        listaProduto[2] = new Produto("Borracha", 1.20, 15);
        listaProduto[3] = new Produto("Lápis", 1.50, 30);

        double valorTotal = 0;
        String nomeProduto = "Luva";
        String nomeProdutoEncontrado = "";
        int nomeProdutoPosicao = 0;
        String menorProdutoEstoque = listaProduto[0].getNome();
        String maiorProdutoEstoque = listaProduto[0].getNome();
        int menorProdutoEstoqueQTD = listaProduto[0].getQtd();
        int maiorProdutoEstoqueQTD = listaProduto[0].getQtd();

        for (int i = 0; i < listaProduto.length; i++) {
            //Imprimi a lista.
            listaProduto[i].exibirProduto();

            //Armazena o maior valor
            valorTotal += listaProduto[i].calcularValorTotal();

            //Procura pelo menor estoque
            if (menorProdutoEstoqueQTD > listaProduto[i].getQtd()) {
                menorProdutoEstoqueQTD = listaProduto[i].getQtd();
                menorProdutoEstoque = listaProduto[i].getNome();
            }

            //Procura pelo maior estoque
            if (maiorProdutoEstoqueQTD < listaProduto[i].getQtd()) {
                maiorProdutoEstoqueQTD = listaProduto[i].getQtd();
                maiorProdutoEstoque = listaProduto[i].getNome();
            }

            //Procura pelo nome do produto
            if (nomeProduto.equals(listaProduto[i].getNome())) {
                nomeProdutoEncontrado = listaProduto[i].getNome();
                nomeProdutoPosicao = i;
            }
        }

        //Imprmir os resultados
        System.out.printf("\nValor Total: %.2f", valorTotal);
        System.out.printf("\nMenor estoque: %s | %d", menorProdutoEstoque, menorProdutoEstoqueQTD);
        System.out.printf("\nMaior estoque: %s | %d", maiorProdutoEstoque, maiorProdutoEstoqueQTD);

        //E aqui faz tratamento de duas mensagens de acordo com o resultado da procura
        if (nomeProdutoEncontrado.equals("")){
            System.out.print("\nProduto não encontrado | -1");
        }else{
            System.out.printf("\nProduto: %s | Posição: %d", nomeProduto, nomeProdutoPosicao);
        }
    }
}
