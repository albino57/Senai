package Lista_Exercicios_Classes.AumentoSalarial_07;

public class Funcionario {
    private String nome;
    private float salario;
    
    public Funcionario(String nome, float salario) {
        this.nome = nome;
        this.salario = salario;
    }

    public void aplicarAumento(float valorAumento){
        if(valorAumento > 10.0f){
            System.out.printf("Percentual %.2f é inválido (Permitido: 0 - 10.0%%).\n", valorAumento);
        }else{
            float salarioReajustado = salario + ((salario * valorAumento) / 100);
            System.out.printf("%s | %.2f -> %.2f\n", nome, salario, salarioReajustado);
        }
    }

}
