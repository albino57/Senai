/*Exercício 7 — Aumento salarial
* Objetivo: chamar um método com validação para cada objeto do vetor.
* Requisitos: crie a classe Funcionario e um vetor com os quatro funcionários de teste. Primeiro, tente
* aplicar 40% de aumento ao primeiro funcionário. Depois, aplique 10% a todos e exiba o salário antes e depois.
*
* Saída esperada:
* Percentual inválido.
* Ricardo | R$ 2500,00 -> R$ 2750,00
* Tereza | R$ 3200,00 -> R$ 3520,00
* Josué | R$ 4100,00 -> R$ 4510,00
* Marlene | R$ 1800,00 -> R$ 1980,00
*/
package Lista_Exercicios_Classes.AumentoSalarial_07;

public class Main {
    public static void main(String[] args) {
        byte qtd = 4;
        Funcionario[] funcionarios = new Funcionario[qtd];

        funcionarios[0] = new Funcionario("Ricardo", 2500.00f);
        funcionarios[1] = new Funcionario("Tereza", 3200.00f);
        funcionarios[2] = new Funcionario("Josué", 4100.00f);
        funcionarios[3] = new Funcionario("Marlene", 1800.00f);

        funcionarios[0].aplicarAumento(40f);
        funcionarios[0].aplicarAumento(10f);
        funcionarios[1].aplicarAumento(5.9f);
        funcionarios[2].aplicarAumento(8.2f);
        funcionarios[3].aplicarAumento(9.9f);
    }
}
