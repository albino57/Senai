package Lista_Exercicios_Classes.DepositoNumeroConta_12;

public class ContaBancaria {
    private String nome;
    private String conta;
    private float saldo;
    
    public ContaBancaria(String nome, String conta, float saldo) {
        this.nome = nome;
        this.conta = conta;
        this.saldo = saldo;
    }

    static void depositar(ContaBancaria[] conta, int index, float valor){
        conta[index].saldo += valor;
        System.out.printf("Conta %s encontrada na posição %d.\n", conta[index].conta, index);
        System.out.printf("%s | %.2f", conta[index].nome, conta[index].saldo);
        System.out.println("\n-----------------------------------");
    }

    static void depositarPorNumero(ContaBancaria[] conta, String contaNum, float valor){
        int numContaVerificada = buscarPorConta(conta, contaNum);
        if(numContaVerificada >= 0){
            depositar(conta, numContaVerificada, valor);
        }else{
            System.out.printf("Conta %s não existe.", contaNum);
        }
    }

    static int buscarPorConta(ContaBancaria[] conta, String contaNum){
        for (int i = 0; i < conta.length; i++) {
            if(conta[i].conta.equals(contaNum)){
                return i;
            }
        }
        return -1;
    }

    public String getNome() {
        return nome;
    }

    public String getConta() {
        return conta;
    }

    public float getSaldo() {
        return saldo;
    }
}
