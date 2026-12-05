package Classes.produtoEncapsulada_03;

public class Main {
    public static void main(String[] args) {
        Produto prodCaneta = new Produto("Caneta", 2.50, 40);
        Produto prodBorracha = new Produto("Borracha", 1.20, -5);

        prodCaneta.mostrarProduto();
        prodBorracha.mostrarProduto();
        
        prodCaneta.setPreco(0);
    }
}
