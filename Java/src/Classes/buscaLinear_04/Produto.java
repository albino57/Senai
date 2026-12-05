package Classes.buscaLinear_04;

public class Produto {
    private String nome;
    private double preco;
    private int qtd;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
        this.qtd = 0;
    }

    public Produto(String nome, double preco, int qtd) {
        this.nome = nome;
        this.preco = preco;
        this.qtd = qtd;
    }

    public void exibirProduto() {
        System.out.println(nome + " - Preço: " + preco + " | Quantidade: " + qtd);
    }

    public double calcularValorTotal() {
        return preco * qtd;
    }

    // GETTERS ↓
    public int getQtd() {
        return qtd;
    }

    public String getNome() {
        return nome;
    }

}
