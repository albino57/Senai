package Classes.bubbleSort_05;

public class OrdenarNotas {
    private String nome;
    private int nota;
    
    public OrdenarNotas(String nome, int nota) {
        this.nome = nome;
        this.nota = nota;
    }

    public double[] ordenar(String rotulo, int[] notas){
        double[] vetor = new double[notas.length];
        
        for (int i = 0; i < vetor.length; i++) {
            vetor[i] = notas[i];    
        }

        for (int i = 0; i < vetor.length -1; i++) {
            for (int j = 0; j < vetor.length -1 -i; j++) {
                if(vetor[j] > vetor[j+1]){
                    double aux = vetor[j];
                    vetor[j] = vetor[j+1];
                    vetor[j+1] = aux;
                }
            }
        }
        return vetor;
    }

    //Getters
    public String getNome() {
        return nome;
    }

    public int getNota() {
        return nota;
    }

    
}
