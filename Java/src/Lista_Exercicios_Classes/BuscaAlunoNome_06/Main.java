/*Exercício 6 — Busca de aluno pelo nome
* Objetivo: aplicar a busca linear em um vetor de objetos.
* Requisitos: com o vetor do exercício 1, crie o método static int buscarPorNome(Aluno[] alunos,
* String nome), que devolve a posição do aluno ou -1. Compare os nomes com equals(). Teste com
* "Severino" e com "Fernanda".
*
* Saída esperada:
* Severino | média: 7.25
* Fernanda: aluno não encontrado.
*/
package Lista_Exercicios_Classes.BuscaAlunoNome_06;

public class Main {
    public static void main(String[] args) {
        byte qtd = 4;
        Aluno[] aluno = new Aluno[qtd];

        aluno[0] = new Aluno("Luiz", 7.9f, 7.0f);
        aluno[1] = new Aluno("Patrícia", 7.5f, 6.1f);
        aluno[2] = new Aluno("Severino", 2.5f, 7.1f);
        aluno[3] = new Aluno("Jackson", 5.5f, 9.1f);

        String nomeDoAluno = "Severino";
        byte index = Aluno.buscarPorNome(aluno, nomeDoAluno);
        if(index >= 0){
            float media = (aluno[index].getNota1() + aluno[index].getNota2()) / 2;
            System.out.printf("%s | média: %.2f", aluno[index].getNome(), media);
        }else{
            System.out.printf("%s: aluno não encontrado.", nomeDoAluno);
        }

        System.out.println();

        String nomeDoAluno2 = "Fernanda";
        byte index2 = Aluno.buscarPorNome(aluno, nomeDoAluno2);
        if(index2 >= 0){
            float media = (aluno[index2].getNota1() + aluno[index2].getNota2()) / 2;
            System.out.printf("%s | média: %.2f", aluno[index2].getNome(), media);
        }else{
            System.out.printf("%s: aluna(o) não encontrado.", nomeDoAluno2);
        }
    }
}
