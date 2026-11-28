package Classes.Produto_02;

public class Produto {
    private String nome;
    private double preco;
    private int quantidade;

    public Produto(String nome, double preco){
        this.nome = nome;
        this.preco = preco;
        this.quantidade = 0;
    }

    public void adicionarEstoque(int qtd){
        if(qtd < 1){ 
            System.out.println("Não é possível adicionar um valor 0 no estoque!");
        }else{
            this.quantidade += qtd;
        }
    }

    public void removerEstoque(int qtd){
        if(qtd < 1){
            System.out.println("Não é possível remover um valor 0 do estoque!");
        }else if(this.quantidade < 1){
            System.out.println("Não há itens no estoque para remover!");
        }else{
            this.quantidade -= qtd;
        } 
    }

    public void calcularValorTotal(){
        double valorTotal = this.preco * this.quantidade;
        System.out.print("Nome: " + this.nome);
        System.out.printf(" | Preço: R$ %.2f", this.preco);
        System.out.print(" | Quantidade: " + this.quantidade);
        System.out.printf(" | Valor total: R$ %.2f", valorTotal);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }

    
}
