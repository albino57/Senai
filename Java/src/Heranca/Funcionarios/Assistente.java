package Heranca.Funcionarios;

public class Assistente extends Funcionarios{
    private double adicional;

    public Assistente(String nome, String cpf, double salario, double adicional) {
        super(nome, cpf, salario);
        this.adicional = adicional;
    }

    public double getAdicional() {
        return adicional;
    }

}
