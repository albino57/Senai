package Lista_Exercicios_Classes.FuncionariosFaixaSalarial_13;

public class Funcionarios {
    private String nome;
    private float salario;
    
    public Funcionarios(String nome, float salario) {
        this.nome = nome;
        this.salario = salario;
    }

    public static void exibirFaixaSalarial(Funcionarios[] funcionario, float minimo, float maximo){
        byte qtd = 0;
        System.out.printf("Faixa de R$ %.2f a R$ %.2f:\n", minimo, maximo);

        for (int i = 0; i < funcionario.length; i++) {
            if(funcionario[i].salario >= minimo && funcionario[i].salario <= maximo){
                System.out.printf("%s | R$ %.2f\n", funcionario[i].nome, funcionario[i].salario);
                qtd++;
            }
        }

        if(qtd > 0) System.out.printf("Encontrados: %d", qtd);
        else System.out.print("Nenhum funcionário nessa faixa.");
        System.out.println("\n");
    }
}
