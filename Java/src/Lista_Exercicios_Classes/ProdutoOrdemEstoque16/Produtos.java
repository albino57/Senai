package Lista_Exercicios_Classes.ProdutoOrdemEstoque16;

public class Produtos {
    private String nome;
    private double preco;
    private int estoque;
    
    public Produtos(String nome, double preco, int estoque) {
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
    }
    
    public static void ordenarVetor(Produtos[] produto){
        for (int i = 0; i < produto.length -1; i++) {
            for (int j = 0; j < produto.length -i -1; j++) {
                if(produto[j].estoque < produto[j+1].estoque){
                    produto[produto.length-1] = produto[j];
                    produto[j] = produto[j+1];
                    produto[j+1] = produto[produto.length-1]; 
                }
            }
        }
    }

    public static void renderizarVetor(Produtos[] produto){
        for (int i = 0; i < produto.length-1; i++) {
            System.out.printf("%s | %.2f | %d un.", produto[i].nome, produto[i].preco, produto[i].estoque);
            System.out.println();
        }
    }
}
