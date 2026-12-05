/*
* 1. Pesquisa de valores:
* Leia 10 números inteiros em um vetor. Mostre os números, quantos são pares, quantos são
* ímpares e a soma de todos.
*
* Entrada: 3 8 5 12 7 10 1 4 9 6
*
* 3 8 5 12 7 10 1 4 9 6
* Pares: 5
* Ímpares: 5
* Soma: 65
*/
using System.Reflection;
public class PesquisaValores_01
{
    public static void Main(string[] args)
    {
        int[] vetor = new int[10];
        //int[] vetor = {3, 8, 5, 12, 7, 10, 1, 4, 9, 6};

        for (int i = 0; i < vetor.Length; i++)
        {
            Console.Write($"Digite o {i+1}ºN de {vetor.Length}: ");
            vetor[i] = Convert.ToInt32(Console.ReadLine()); 
        }
        Console.WriteLine("-------------------------");

        Console.WriteLine(string.Join(" ", vetor));
        Console.WriteLine($"Pares--: {ParNumero(vetor)}");
        Console.WriteLine($"Impares: {ImparNumero(vetor)}");
        Console.WriteLine($"Soma---: {SomarNumeros(vetor)}");
    }

    public static int ImparNumero(int[] vetor)
    {
        int impar = 0;
        for (int i = 0; i < vetor.Length; i++)
        {
            if (vetor[i] % 2 != 0)
            {
                impar++;
            }
        }
        return impar;
    }

    public static int ParNumero(int[] vetor)
    {
        int par = 0;
        for (int i = 0; i < vetor.Length; i++)
        {
            if (vetor[i] % 2 == 0)
            {
                par++;
            }
        }
        return par;
    }

    public static int SomarNumeros(int[] vetor)
    {
        int soma = 0;
        for (int i = 0; i < vetor.Length; i++)
        {
            soma += vetor[i];
        }
        return soma;
    }
}
/*
* cw → expande para Console.WriteLine();
* svm → expande o método Main inteiro:
* ctor → gera um construtor da classe
* prop → gera uma propriedade (public int MyProperty { get; set; })
* for, foreach, while, if, try → estruturas de controle prontas, igual Java
*/