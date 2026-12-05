package Classes.produto_02;

public class Main {
    public static void main(String[] args) {
        Produto produto = new Produto("Lápis", 1.50);
        produto.adicionarEstoque(10);
        produto.removerEstoque(5);
        if(produto.getQuantidade() < 1){
            System.out.println("Erro: existe valor 0 que não pode ser calculado! ");
        }else{
            produto.calcularValorTotal();
        }

        System.out.println("\n---------------------------------");

        Produto produto2 = new Produto("Borracha", 0.50);
        produto2.adicionarEstoque(0);
        produto2.removerEstoque(5);
        if(produto2.getQuantidade() < 1){
            System.out.println("Estoque insuficiente! ");
        }else{
            produto2.calcularValorTotal();
        }
    }
}
