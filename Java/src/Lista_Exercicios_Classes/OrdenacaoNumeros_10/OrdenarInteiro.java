package Lista_Exercicios_Classes.OrdenacaoNumeros_10;

public class OrdenarInteiro {
    private int qtd = 0;
    private int[] numeros = new int[qtd];
    
    public OrdenarInteiro(int qtd, int[] numeros) {
        this.qtd = qtd;
        this.numeros = numeros;
    }

    public void ordenar(){
        for (int i = 0; i < numeros.length -1; i++) {
            for (int j = 0; j < numeros.length -1 -i; j++) {
                if(numeros[j] > numeros[j+1]){
                    int auxiliar = numeros[j];
                    numeros[j] = numeros[j+1];
                    numeros[j+1] = auxiliar;
                }
            }
        }
    }

    public int[] getNumeros() {
        return numeros;
    }
}