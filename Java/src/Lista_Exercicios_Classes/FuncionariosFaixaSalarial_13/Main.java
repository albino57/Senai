/*Exercício 13 — Funcionários em uma faixa salarial
* Objetivo: aplicar uma condição com dois limites durante o percurso do vetor.
* Requisitos: crie um vetor com os quatro funcionários de teste e o método static void
* exibirFaixaSalarial(Funcionario[] funcionarios, double minimo, double maximo). O método exibe a
* faixa, o nome e o salário de cada funcionário com salário entre minimo e maximo (os dois limites
* entram na faixa) e, ao final, a quantidade encontrada. Se nenhum funcionário estiver na faixa, exibe
* "Nenhum funcionário nessa faixa.". Teste com as faixas de R$ 2000,00 a R$ 3500,00 e de R$ 5000,00 a R$ 8000,00.
*
* Saída esperada:
* Faixa de R$ 2000,00 a R$ 3500,00:
* Ricardo | R$ 2500,00
* Tereza | R$ 3200,00
* Encontrados: 2
* Faixa de R$ 5000,00 a R$ 8000,00:
* Nenhum funcionário nessa faixa.
*/
package Lista_Exercicios_Classes.FuncionariosFaixaSalarial_13;

public class Main {
    public static void main(String[] args) {
        byte qtd = 4;
        Funcionarios[] funcionario = new Funcionarios[qtd];

        funcionario[0] = new Funcionarios("Rafael Albino", 3500.50f);
        funcionario[1] = new Funcionarios("João Albino", 1500.50f);
        funcionario[2] = new Funcionarios("Juana Albino", 3400.10f);
        funcionario[3] = new Funcionarios("Jorge Albino", 2599.99f);

        Funcionarios.exibirFaixaSalarial(funcionario, 2500.00f, 3500.00f);
        Funcionarios.exibirFaixaSalarial(funcionario, 5000.00f, 8000.00f);
    }
}
