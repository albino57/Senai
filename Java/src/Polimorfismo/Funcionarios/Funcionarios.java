package Polimorfismo.Funcionarios;

public class Funcionarios {
    private String nome;
    private String cpf;
    protected double salario;

    public Funcionarios(String nome, String cpf, double salario) {
        this.nome = nome;
        this.cpf = cpf;
        this.salario = salario;
    }

    public void exibirDados() {
        System.out.printf("Nome: %s\nCPF: %s\nSalário: R$ %.2f", nome, cpf, salario);
        System.out.println();
    }

    public double aumentarSalario(){
        return salario;
    }
}
