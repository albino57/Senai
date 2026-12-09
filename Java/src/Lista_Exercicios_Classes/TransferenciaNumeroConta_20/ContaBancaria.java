package Lista_Exercicios_Classes.TransferenciaNumeroConta_20;

public class ContaBancaria {
    private String nome;
    private String conta;
    private float saldo;

    public ContaBancaria(String nome, String conta, float saldo) {
        this.nome = nome;
        this.conta = conta;
        this.saldo = saldo;
    }

    public static void imprimirContas(ContaBancaria[] contas){
        for (byte i = 0; i < contas.length; i++) {
            System.out.printf("\n%s | %s | %.2f", contas[i].conta, contas[i].nome, contas[i].saldo);
        }
    }

    public static void transferirPorNumero(ContaBancaria[] contas, String origem, String destino, double valor) {
        boolean origemExiste = false, destinoExiste = false;
        byte indexOrigem = -1, indexDestino = -1;

        //Tenta encontrar as contas.
        for (byte i = 0; i < contas.length; i++) {
            if (contas[i].conta.equals(origem)){
                origemExiste = true;
                indexOrigem = i;
            }
            
            if (contas[i].conta.equals(destino)){
                destinoExiste = true;
                indexDestino = i;
            }
        }

        //Checa se realmente elas existem para fazer a transação em segurança
        if(origemExiste == true && destinoExiste == true){
            contas[indexOrigem].saldo -= valor;
            contas[indexDestino].saldo += valor;
        }

        if(origemExiste == false || destinoExiste == false){
            System.out.printf("Conta %s ou %s não foi encontrada.", origem, destino);
        }
    }
}
