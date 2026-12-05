package Lista_Exercicios_Classes.BonuscontaSaldoBaixo_09;

public class ContaBancaria {
    private String nome;
    private String conta;
    private float saldo;
    
    public ContaBancaria(String nome, String conta, float saldo) {
        this.nome = nome;
        this.conta = conta;
        this.saldo = saldo;
    }

    public void depositar(float valor){
        if(this.saldo < 500) this.saldo += valor;
    }

    public void imprimirContas(){
            System.out.printf("%s | R$: %.2f\n", nome, saldo);
    }

    public String getNome() {return nome;}
    public String getConta() {return conta;}
    public float getSaldo() {return saldo;}

    public void setNome(String nome) {this.nome = nome;}
    public void setConta(String conta) {this.conta = conta;}
    public void setSaldo(float saldo) {this.saldo = saldo;}
}
