package Polimorfismo.Funcionarios;

public class Gerente extends Funcionarios{
    private String setor;

    public Gerente(String nome, String cpf, double salario, String setor) {
        super(nome, cpf, salario);
        this.setor = setor;
    }

    public String getSetor() {
        return setor;
    }

    @Override
    public double aumentarSalario() {
        return salario * 0.1;
    }
}