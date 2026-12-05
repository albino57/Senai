/*Exercício 1 — Médias dos alunos
* Objetivo: criar um vetor de objetos e percorrê-lo.
* Requisitos: crie a classe Aluno e um vetor com os quatro alunos de teste. Exiba o nome e a média de cada um.
*
* Saída esperada:
* Luiz | média: 8.5
* Patrícia | média: 5.5
* Severino | média: 7.25
* Jackson | média: 9.0
*/
package Lista_Exercicios_Classes.MediaAlunos01;

public class Main {
    public static void main(String[] args) {
    byte qtd = 4;
    Aluno[] aluno = new Aluno[qtd];

    aluno[0] = new Aluno("Luiz", 7.9f, 7.0f);
    aluno[1] = new Aluno("Patrícia", 7.5f, 6.1f);
    aluno[2] = new Aluno("Severino", 2.5f, 7.1f);
    aluno[3] = new Aluno("Jackson", 5.5f, 9.1f);

    for (int i = 0; i < aluno.length; i++) {
        aluno[i].calcularMedia();
    }
    
    }
}
