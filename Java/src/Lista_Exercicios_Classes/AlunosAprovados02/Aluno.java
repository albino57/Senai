package Lista_Exercicios_Classes.AlunosAprovados02;

public class Aluno {
    private String nome;
    private float nota1, nota2;
    
    public Aluno(String nome, float nota1, float nota2) {
        this.nome = nome;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }

    public void aprovado(){
        float media = (nota1 + nota2)/2;

        if(media >= 7f){
            System.out.printf("> %s <\n", nome);
        }
    }    
}
