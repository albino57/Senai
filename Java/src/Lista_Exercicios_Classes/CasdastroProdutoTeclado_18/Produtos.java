package Lista_Exercicios_Classes.CasdastroProdutoTeclado_18;

public class Produtos {
    private String nome;
    private double preco;
    private int estoque;

    public Produtos(String nome, double preco, int estoque) {
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
    }

    public static int procurarMaiorValor(Produtos[] produto) {
        int index = 0;
        if (produto.length > 1) { //Entra no if se for maior que 1, porque se não for e entrar, vai ler uma posição que não existe e dar erro!
            for (int i = 0; i < produto.length - 1; i++) {
                if (produto[i].estoque > produto[i + 1].estoque)
                    index = i;
            }
        }else{
            index = 1;
        }
        return index;
    }

    public static double calcularValorTotal(Produtos[] produto) {
        double valorTotal = 0.0;

        for (int i = 0; i < produto.length; i++) {
            valorTotal += produto[i].preco * produto[i].estoque;
        }

        return valorTotal;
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
