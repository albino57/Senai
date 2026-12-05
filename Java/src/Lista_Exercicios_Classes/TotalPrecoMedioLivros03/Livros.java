package Lista_Exercicios_Classes.TotalPrecoMedioLivros03;

public class Livros {
    private String nome;
    private float preco;
    
    public Livros(String nome, float preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public float getPreco() {
        return preco;
    }
    
    public String getNome() {
        return nome;
    }   
}
