package Lista_Exercicios_Classes.ContasFaixaSaldo_15;

public class ContaBancarias {
    private String nome;
    private String conta;
    private double saldo;
    
    public ContaBancarias(String nome, String conta, double saldo) {
        this.nome = nome;
        this.conta = conta;
        this.saldo = saldo;
    }
    
    static int contarNaFaixa(ContaBancarias[] contas, double minimo, double maximo){
        int contador = 0;
        for (int i = 0; i < contas.length; i++) {
            if(contas[i].saldo >= minimo && contas[i].saldo <= maximo) contador++;
        }
        return contador;
    }
}
