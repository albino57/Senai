package Classes.bubbleSort_05;

public class Main {

    public static void lerVetor(String rotulo, double[] numeros){
        System.out.print(rotulo);
        for (int i = 0; i < numeros.length; i++) {
            if(i == 0) System.out.print(" " + numeros[i]);
            else System.out.print(" | " + numeros[i]);
        }
        System.out.println();  
    }
    public static void main(String[] args) {
        double[] numeros = {7.5, 9.0, 4.5, 8.0, 6.0};

        lerVetor("Antes------:", numeros);

        //Ordena as notas em modo Crescente.
        for (int i = 0; i < numeros.length -1; i++) {
            for (int j = 0; j < numeros.length -1 -i; j++) {
                if(numeros[j] > numeros[j+1]){
                    double aux = numeros[j];
                    numeros[j] = numeros[j+1];
                    numeros[j+1] = aux;
                }
            }
        }
        lerVetor("Crescente--:", numeros);

        //Ordena as notas em modo Decrescente.
        for (int i = numeros.length -1; i > 0; i--) {
            for (int j = numeros.length -i; j > 0; j--) {
                if(numeros[j-1] < numeros[j]){
                    double aux = numeros[j-1];
                    numeros[j-1] = numeros[j];
                    numeros[j] = aux;
                }
            }
        }
        lerVetor("Decrescente:",numeros);
    }
}
