package Lista_Exercicios_Classes.RankingAlunos_17;

public class Aluno {
    private String nome;
    private float nota1, nota2, media;
    
    public Aluno(String nome, float nota1, float nota2) {
        this.nome = nome;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }

    public static void calcularMedia(Aluno[] aluno){
        for (int i = 0; i < aluno.length-1; i++) {
            aluno[i].media = (aluno[i].nota1 + aluno[i].nota2)/2;
        }
    }

    public static void ordenarMedia(Aluno[] aluno){
        for (int i = 0; i < aluno.length-1; i++) {
            for (int j = 0; j < aluno.length-i-1; j++) {
                if(aluno[j].media < aluno[j+1].media){
                    aluno[aluno.length-1] = aluno[j];
                    aluno[j] = aluno[j+1];
                    aluno[j+1] = aluno[aluno.length-1];
                }
            }
        }
    }

    public String getNome() {
        return nome;
    }

    public float getNota1() {
        return nota1;
    }

    public float getNota2() {
        return nota2;
    }

    public float getMedia() {
        return media;
    }

    
}
