/*Exercício 8 — Livros por autor
* Objetivo: percorrer o vetor inteiro contando as ocorrências de um valor.
* Requisitos: com o vetor do exercício 3, crie o método static int contarPorAutor(Livro[] livros, String
* autor), que devolve quantos livros são do autor informado. Teste com "Machado de Assis" e com "Clarice Lispector".
*
* Saída esperada:
* Machado de Assis: 2 livro(s)
* Clarice Lispector: 0 livro(s)
*/
package Lista_Exercicios_Classes.LivrosPorAutor_08;

public class Main {

    public static void checarQtdLivros(String nomeAutor, byte qtdLivros){
        if(qtdLivros > 1) System.out.printf("%s: %d livros", nomeAutor, qtdLivros);
        else if(qtdLivros > 0) System.out.printf("%s: %d livro", nomeAutor, qtdLivros);
        else System.out.printf("%s: Não tem livros publicados", nomeAutor);
    }

    public static void main(String[] args) {
        byte qtd = 5;
        Livros[] livro = new Livros[qtd];

        livro[0] = new Livros("Rafael Albino","Java para leigos", 99.90f);
        livro[1] = new Livros("Rafael Albino","Javeiro Intermediário", 149.90f);
        livro[2] = new Livros("Paulo Eduardo","Mundo Avançado do Java", 219.50f);
        livro[3] = new Livros("Junior Souza","Java + Banco", 55.99f);
        livro[4] = new Livros("Paulo Eduardo","Java 25 LTS - Aprendo novos conceitos", 349.90f);

        String nomeAutor = "Rafael Albino";
        byte qtdLivros = Livros.contarPorAutor(livro, nomeAutor);
        checarQtdLivros(nomeAutor, qtdLivros);
        System.out.println();

        nomeAutor = "Junior Souza";
        qtdLivros = Livros.contarPorAutor(livro, nomeAutor);
        checarQtdLivros(nomeAutor, qtdLivros);
        System.out.println();

        nomeAutor = "Clarice Lispector";
        qtdLivros = Livros.contarPorAutor(livro, nomeAutor);
        checarQtdLivros(nomeAutor, qtdLivros);
        System.out.println();
    }
}
