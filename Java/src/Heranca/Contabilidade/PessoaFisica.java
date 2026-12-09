package Heranca.Contabilidade;

public class PessoaFisica extends Contribuintes{
    private String cpf;

    public PessoaFisica(String nome, double rendimentos, String cpf) {
        super(nome, rendimentos);
        this.cpf = cpf;
    }

    @Override
    public String toString() {
        return super.toString() + "PessoaFisica [cpf=" + cpf + "]";
    }

    @Override
    public double calcularImposto() {
        return rendimentos * 0.12;
    }
    
}
