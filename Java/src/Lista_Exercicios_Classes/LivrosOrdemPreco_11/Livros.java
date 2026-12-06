package Lista_Exercicios_Classes.LivrosOrdemPreco_11;

public class Livros {
    private String nome;
    private float preco;

    public Livros(String nome, float preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public static void ordernarVetorObjetvo(Livros[] livro) {
        for (byte i = 0; i < livro.length - 1; i++) {
            for (byte j = 0; j < livro.length - i - 1; j++) {
                if (livro[j].preco > livro[j+1].preco) {
                    livro[livro.length-1] = livro[j];
                    livro[j] = livro[j+1];
                    livro[j+1] = livro[livro.length-1];
                }
            }
        }
        livro[livro.length-1] = new Livros(null, 0); //Aqui zera a ultima posição
    }

    public static void renderizarVetor(Livros[] livro){
        for (int i = 0; i < livro.length -1; i++) { //Aqui precisa do -1 para não imprimir a última posição usada como se fosse uma variável Auxiliar.
            System.out.println(livro[i].nome + " | " + livro[i].preco);
        }
    }
}
