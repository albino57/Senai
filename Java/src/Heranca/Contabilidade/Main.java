package Heranca.Contabilidade;

public class Main {
    public static void main(String[] args) {
        PessoaFisica pFisica = new PessoaFisica("Rafael Albino", 5000.00, "000.111.222-99");
        PessoaJuridica pJuridica = new PessoaJuridica("Padaria Java", 50000.00, "000.111.0001");

        System.out.println(pFisica);
        System.out.printf("Imposta a pagar: R$ %.2f", pFisica.calcularImposto());
        System.out.print("\n--------------------------------------\n");
        System.out.println(pJuridica);
        System.out.printf("Imposta a pagar: R$ %.2f", pJuridica.calcularImposto());
    }
}
