/*Exercício 12 — Depósito pelo número da conta
* Objetivo: usar a posição devolvida pela busca para alterar o objeto encontrado.
* Requisitos: crie um vetor com as quatro contas de teste e os dois métodos abaixo.
*
* static int buscarPorConta(ContaBancaria[] contas, int numero): percorre o vetor comparando
* getConta() com numero e devolve a posição da conta ou -1.
*
* static void depositarPorNumero(ContaBancaria[] contas, int numero, double valor): chama
* buscarPorConta(). Se a conta não existir, exibe "Conta NUMERO não encontrada.". Se existir,
* exibe a posição, chama depositar() na conta encontrada e exibe titular e saldo.
* No main, deposite 250.0 na conta 20011 e 100.0 na conta 55555.
*
* Saída esperada:
* Conta 20011 encontrada na posição 2.
* Raimundo Costa | 550.0
* Conta 55555 não encontrada.
*/
package Lista_Exercicios_Classes.DepositoNumeroConta_12;

public class Main {
    public static void main(String[] args) {
        byte qtd = 4;
        ContaBancaria[] conta = new ContaBancaria[qtd];

        conta[0] = new ContaBancaria("Rafael Albino", "20011", 0);
        conta[1] = new ContaBancaria("Carina Albino", "55556", 0);
        conta[2] = new ContaBancaria("Paulo Silva", "00031", 0);
        conta[3] = new ContaBancaria("Jonas Albino", "00044", 0);

        ContaBancaria.depositarPorNumero(conta, "20011", 500f);
        ContaBancaria.depositarPorNumero(conta, "00031", 250f);
        ContaBancaria.depositarPorNumero(conta, "55555", 250f);
        
    }
}
