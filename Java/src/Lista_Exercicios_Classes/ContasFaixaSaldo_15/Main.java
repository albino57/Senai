/*Exercício 15 — Contas em uma faixa de saldo
* Objetivo: criar um método que conta os objetos que atendem a uma condição e reutilizá-lo com valores diferentes.
* Requisitos: crie um vetor com as quatro contas de teste e o método
* static int contarNaFaixa(ContaBancaria[] contas, double minimo, double maximo), que devolve quantas contas
* têm saldo entre minimo e maximo (os dois limites entram na faixa). No main, chame o método para
* as faixas de R$ 300,00 a R$ 1000,00, de R$ 1000,00 a R$ 2000,00 e de R$ 2000,00 a R$ 5000,00.
*
* Saída esperada:
* Saldo entre R$ 300,00 e R$ 1000,00: 2 conta(s)
* Saldo entre R$ 1000,00 e R$ 2000,00: 1 conta(s)
* Saldo entre R$ 2000,00 e R$ 5000,00: 0 conta(s)
*/
package Lista_Exercicios_Classes.ContasFaixaSaldo_15;

public class Main {
    public static void main(String[] args) {
        byte qtd = 4;
        ContaBancarias[] contaBancaria = new ContaBancarias[qtd];

        contaBancaria[0] = new ContaBancarias("Rafael", "0001", 500.00);
        contaBancaria[1] = new ContaBancarias("Carina", "0002", 1000.00);
        contaBancaria[2] = new ContaBancarias("Jorge",  "0004", 2000.00);
        contaBancaria[3] = new ContaBancarias("João",   "0005", 6000.00);

        imprimirFaixaContas(contaBancaria, 300.00, 1000.00);
        imprimirFaixaContas(contaBancaria, 1000.01, 2000.00);
        imprimirFaixaContas(contaBancaria, 2000.01, 5000.00);
    }

    public static void imprimirFaixaContas(ContaBancarias[] contas, double minimo, double maximo){
        int contContas = 0;
        contContas = ContaBancarias.contarNaFaixa(contas, minimo, maximo);

        if (contContas > 1) {
            System.out.printf("\nSaldo entre R$ %.2f e R$ %.2f: %d contas.", minimo, maximo, contContas);
        }else{
            System.out.printf("\nSaldo entre R$ %.2f e R$ %.2f: %d conta.", minimo, maximo, contContas);
        }
    }
}
