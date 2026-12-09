package Heranca.Contabilidade;

public class Contribuintes {
    private String nome;
    protected double rendimentos;
    
    public Contribuintes(String nome, double rendimentos) {
        this.nome = nome;
        this.rendimentos = rendimentos;
    }
    
    public double calcularImposto(){
        return 0.0;
    }

    public String getNome() {
        return nome;
    }

    public double getRendimentos() {
        return rendimentos;
    }

    @Override
    public String toString() {
        return "Contribuintes [nome=" + nome + ", rendimentos=" + rendimentos + "]";
    }
}
