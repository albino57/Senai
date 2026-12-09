package Polimorfismo.Funcionarios;

public class Assistente extends Funcionarios{
    private double adicional;

    public Assistente(String nome, String cpf, double salario, double adicional) {
        super(nome, cpf, salario);
        this.adicional = adicional;
    }

    public double getAdicional() {
        return adicional;
    }

    @Override
    public double aumentarSalario() {
        return salario * 0.2 + adicional;
    }

}
