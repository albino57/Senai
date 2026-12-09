package Lista_Exercicios_Classes.RetiradaEstoqueBusca_19;

public class Produto {
    private String nome;
    private double preco;
    private int estoque;
    
    public Produto(String nome, double preco, int estoque) {
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
    }
    
    public static byte encontrarProduto(Produto[] produtos, String nomeProduto, short qtdRemover){
        for (byte i = 0; i < produtos.length; i++) {
            if(produtos[i].nome.equals(nomeProduto)){
                if(qtdRemover > produtos[i].estoque){ //Aqui preciso checar se o valor de remoção é maior que o estoque.
                    return -2;
                }
                removerEstoque(produtos, qtdRemover, i);
                return i;
            }
        }
        return -1;
    }

    //Método que é uma sobrecarga que apenas descobre qual o index do nome do produto. Evita um bug lá na Main de acessar posição inxistente como a -2;
    public static byte encontrarProduto(Produto[] produtos, String nomeProduto){
        for (byte i = 0; i < produtos.length; i++) {
            if(produtos[i].nome.equals(nomeProduto)){
                return i;
            }
        }
        return 0;
    }

    public static void removerEstoque(Produto[] produtos ,short qtdRemover, byte index){
        produtos[index].estoque -= qtdRemover;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getEstoque() {
        return estoque;
    }

    
}
