/*Exercício 20 — Transferência pelo número da conta
* Objetivo: combinar duas buscas e uma operação entre objetos.
* Requisitos: crie um vetor com José Almeida, Francisca Lima e Raimundo Costa (as três primeiras
* contas de teste). Use o método buscarPorConta() do exercício 12 e crie o método static void
* transferirPorNumero(ContaBancaria[] contas, int origem, int destino, double valor), que busca as
* duas contas e chama transferir() da conta de origem. Se uma das contas não existir, o método exibe
* "Conta não encontrada.". Transfira 200.0 da conta 10022 para a 20011 e tente transferir 50.0 da
* conta 99999 para a 10011. Por fim, exiba número, titular e saldo de todas as contas.
*
* Saída esperada:
* Conta não encontrada.
* 10011 | José Almeida | 500.0
* 10022 | Francisca Lima | 1000.0
* 20011 | Raimundo Costa | 500.0
*/
package Lista_Exercicios_Classes.TransferenciaNumeroConta_20;

public class Main {
    public static void main(String[] args) {
        byte qtd = 3;
        ContaBancaria[] conta = new ContaBancaria[qtd];

        conta[0] = new ContaBancaria("José Almeida", "10011", 500.00f);
        conta[1] = new ContaBancaria("Francisca Lima", "10022", 500.00f);
        conta[2] = new ContaBancaria("Raimundo Costa", "20011", 500.00f);

        ContaBancaria.transferirPorNumero(conta, "99999", "20011", 400.00f);
        ContaBancaria.transferirPorNumero(conta, "10022", "20011", 200.00f);

        ContaBancaria.imprimirContas(conta);
    }
}
