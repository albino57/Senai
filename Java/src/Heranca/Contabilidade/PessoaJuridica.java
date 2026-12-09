package Heranca.Contabilidade;

public class PessoaJuridica extends Contribuintes{
    private String cnpj;

    public PessoaJuridica(String nome, double rendimentos, String cnpj) {
        super(nome, rendimentos);
        this.cnpj = cnpj;
    }

    @Override
    public String toString() {
        return super.toString() + "PessoaJuridica [cnpj=" + cnpj + "]";
    }

    @Override
    public double calcularImposto() {
        return rendimentos * 0.15;
    }

    
}
