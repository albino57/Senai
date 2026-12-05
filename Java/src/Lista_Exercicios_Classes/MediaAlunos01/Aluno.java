package Lista_Exercicios_Classes.MediaAlunos01;

public class Aluno{
    private String nome;
    private float nota1, nota2;
    
    public Aluno(String nome, float nota1, float nota2) {
        this.nome = nome;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }

    public void calcularMedia(){
        float media = (nota1 + nota2)/2;
        System.out.printf("%s | média: %.2f\n", nome, media);
    }
}
