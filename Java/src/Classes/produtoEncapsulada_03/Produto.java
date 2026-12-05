package Classes.produtoEncapsulada_03;

public class Produto {
    private String nome;
    private double preco;
    private int quantidade;
    
    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = 0;
    }

    public Produto(String nome, double preco, int quantidade) {
        this.nome = nome;
        this.preco = preco;
        this.quantidade = adicionarEstoque(quantidade);
    }

    public int adicionarEstoque(int qtd){
        if(qtd <= 0){
            System.out.print("\nEstoque não pode ser <= 0");
            return quantidade;
        }
            return quantidade += qtd;
    }

    public void mostrarProduto(){
        System.out.print("\nProduto: " + nome + "\nPreço: " + preco + "\nQtd: " + quantidade);
        System.out.print("\n------------------");
    }

    //Getters
    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    //Setters
    public void setPreco(double preco) {
        if(preco <= 0){
            System.out.print("\nPreço não pode ser <= 0!");
        }else{
            this.preco = preco;
        }
    }
    
}
