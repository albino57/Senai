/*Exercício 17 — Ranking de alunos
* Objetivo: ordenar objetos em ordem decrescente por um valor calculado.
* Requisitos: com o vetor do exercício 1, ordene os alunos da maior para a menor média, usando
* bubble sort com calcularMedia(), e exiba a posição de cada um no ranking.
*
* Saída esperada:
* Ranking:
* 1º Jackson | 9.0
* 2º Luiz | 8.5
* 3º Severino | 7.25
* 4º Patrícia | 5.5
*/
package Lista_Exercicios_Classes.RankingAlunos_17;

public class Main {
    public static void main(String[] args) {
        byte qtd = 5;
        Aluno[] aluno = new Aluno[qtd];

        aluno[0] = new Aluno("Luiz", 7.9f, 7.0f);
        aluno[1] = new Aluno("Patrícia", 7.5f, 6.1f);
        aluno[2] = new Aluno("Severino", 2.5f, 7.1f);
        aluno[3] = new Aluno("Jackson", 5.5f, 9.1f);

        Aluno.calcularMedia(aluno);
        Aluno.ordenarMedia(aluno);

        for (int i = 0; i < aluno.length-1; i++) {
            System.out.printf("\n%dº %s | %.1f", i+1, aluno[i].getNome(), aluno[i].getMedia());
        }
    }
}
