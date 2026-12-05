package Lista_Exercicios_Classes.LivrosPorAutor_08;

public class Livros {
    private  String autor;
    private String nome;
    private float preco;
    
    public Livros(String autor, String nome, float preco) {
        this.autor = autor;
        this.nome = nome;
        this.preco = preco;
    }

    public static byte contarPorAutor(Livros[] livros, String autor){
        byte cont = 0;
        for (byte i = 0; i < livros.length; i++) {
            if (livros[i].autor.equals(autor)) {
                cont++;
            }
        }
        return cont;
    }

    public String getAutor() {
        return autor;
    }
    
    public String getNome() {
        return nome;
    }   

    public float getPreco() {
        return preco;
    }
}
