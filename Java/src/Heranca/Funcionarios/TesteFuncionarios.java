package Heranca.Funcionarios;

public class TesteFuncionarios {
    public static void main(String[] args) {
        
        Gerente gerente = new Gerente("Rafael", "059", 7500.00, "Financeiro");
        Assistente assistente = new Assistente("Carina", "060", 3800.00, 200);

        System.out.println("=== Gerente ===");
        gerente.exibirDados();
        System.out.println("Setor: " + gerente.getSetor());

        System.out.println("\n=== Assistente ===");
        assistente.exibirDados();
        System.out.println("Adicional: " + assistente.getAdicional());
    }
}
