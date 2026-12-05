/*Exercício 9 — Bônus para contas com saldo baixo
* Objetivo: alterar objetos do vetor por meio dos seus métodos.
* Requisitos: crie um vetor de ContaBancaria com as quatro contas de teste. Deposite 100.0, com
* depositar(), em todas as contas com saldo menor que 500.0 e exiba titular e saldo de todas.
*
* Saída esperada:
* José Almeida | 500.0
* Francisca Lima | 1200.0
* Raimundo Costa | 400.0
* Valéria Nunes | 250.0
*/
package Lista_Exercicios_Classes.BonuscontaSaldoBaixo_09;

public class Main {
    public static void main(String[] args) {
        byte qtd = 4;
        ContaBancaria[] conta = new ContaBancaria[qtd];

        conta[0] = new ContaBancaria("José Almeida", "0001-1", 550.00f);
        conta[1] = new ContaBancaria("Francisca Lima", "0001-2", 400.00f);
        conta[2] = new ContaBancaria("Raimundo Costa", "0001-3", 499.99f);
        conta[3] = new ContaBancaria("Valéria Nunes", "0001-4", 500.00f);

        for (int i = 0; i < conta.length; i++) {
            conta[i].depositar(100f);
            conta[i].imprimirContas();
        }
    }
}
