/*Exercício 2 — Alunos aprovados
* Objetivo: aplicar uma condição durante o percurso do vetor.
* Requisitos: com o vetor do exercício 1, exiba somente os alunos com média maior ou igual a 7.0.
*
* Saída esperada:
* Aprovados:
* Luiz
* Severino
* Jackson
*/
package Lista_Exercicios_Classes.AlunosAprovados02;

public class Main {
    public static void main(String[] args) {
        byte qtd = 4;
        Aluno[] aluno = new Aluno[qtd];

        aluno[0] = new Aluno("Luiz", 7.9f, 7.0f);
        aluno[1] = new Aluno("Patrícia", 7.5f, 6.1f);
        aluno[2] = new Aluno("Severino", 2.5f, 7.1f);
        aluno[3] = new Aluno("Jackson", 5.5f, 9.1f);

        System.out.println("Aprovados: ");
        for (int i = 0; i < aluno.length; i++) {
            aluno[i].aprovado();
        }
    }
}
