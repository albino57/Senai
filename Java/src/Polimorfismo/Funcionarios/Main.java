package Polimorfismo.Funcionarios;

public class Main {
    public static void main(String[] args) {
        Funcionarios[] equipe = new Funcionarios[2];
        equipe[0] = new Assistente("Carina", "060", 3800.00, 200);
        equipe[1] = new Gerente("Rafael", "059", 5000.00, "Financeiro");
        

        System.out.println("=== Gerente ===");
        equipe[1].exibirDados();
        System.out.println("Ajuste: " + equipe[1].aumentarSalario());

        System.out.println("\n=== Assistente ===");
        equipe[0].exibirDados();
        System.out.println("Ajuste: " + equipe[0].aumentarSalario());
    }
}
