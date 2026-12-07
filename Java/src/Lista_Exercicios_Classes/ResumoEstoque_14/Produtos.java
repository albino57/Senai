package Lista_Exercicios_Classes.ResumoEstoque_14;

public class Produtos {
    private String nome;
    private int estoque;

    public Produtos(String nome, int estoque) {
        this.nome = nome;
        this.estoque = estoque;
    }

    public static int maiorEstoque(Produtos[] produto) {
        int maior = produto[0].estoque, index=0;

        for (int i = 0; i < produto.length; i++) {
            if (maior < produto[i].estoque) {
                maior = produto[i].estoque;
                index = i;
            }
        }
        return index;
    }

    public static int somarEstoque(Produtos[] produto) {
        int estoqueSomado = 0;

        for (int i = 0; i < produto.length; i++) {
            estoqueSomado += produto[i].estoque;
        }
        return estoqueSomado;
    }

    public String getNome() {return nome;}
    public int getEstoque() {return estoque;}
}
