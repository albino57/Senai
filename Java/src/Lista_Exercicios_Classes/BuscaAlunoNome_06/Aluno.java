package Lista_Exercicios_Classes.BuscaAlunoNome_06;

public class Aluno{
    private String nome;
    private float nota1, nota2;
    
    public Aluno(String nome, float nota1, float nota2) {
        this.nome = nome;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }

    public static byte buscarPorNome(Aluno[] alunos, String nomeAluno){
        for (byte i = 0; i < alunos.length; i++) {
            if(alunos[i].nome.equals(nomeAluno)){
                return i;
            }
        }
        return -1;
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
}
